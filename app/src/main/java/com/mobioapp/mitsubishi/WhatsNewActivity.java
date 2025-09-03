package com.mobioapp.mitsubishi;


import android.annotation.SuppressLint;
import android.app.ActionBar;
import android.app.ListActivity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.widget.SwipeRefreshLayout;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.mobioapp.mitsubishi.utility.ConnectionDetector;
import com.mobioapp.mitsubishi.utility.JSONParser;
import com.mobioapp.mitsubishi.utility.MyContactDataSource;
import com.mobioapp.mitsubishi.utility.SwipeJson;
import com.mobioapp.mitsubishi.utility.URLs;
import com.mobioapp.mitsubishi.utility.AnnouncementAdapter;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;

public class  WhatsNewActivity extends ListActivity implements SwipeRefreshLayout.OnRefreshListener{


    private SwipeRefreshLayout swipeView;
    boolean refreshToggle = true;

	ListView lv;
    HashMap<String, String> map;
    ArrayList<HashMap<String, String>> mylist = new ArrayList<HashMap<String, String>>();
    ArrayList<HashMap<String, String>> offlineList = new ArrayList<HashMap<String, String>>();

    public static ArrayList<HashMap<String, String>> swipeList = new ArrayList<HashMap<String, String>>();

    String title = " ";
    String updated_at = " ";
    String details = " ";
    String id = " ";
    String status = " ";
    String created_at = " ";
    String human_date = " ";
    String thumbs = " ";
    String full = " ";
    String medium = " ";
    ProgressDialog Progress;
    ConnectionDetector cd;

    JSONArray notifications = null;
    JSONParser jParser;
    JSONObject json;

    private MyContactDataSource datasource;

    AnnouncementAdapter mAnnouncementAdapter;
    ActionBar actionBar;

    Toolbar tBar;
    TextView toolbar_title;
    ImageView toolbar_icon;
    Typeface tf;
    @SuppressLint("NewApi")
	@SuppressWarnings("deprecation")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // TODO Auto-generated method stub
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_whats_new);

        tf = Typeface.createFromAsset(getAssets(), "font/BebasNeue Bold.ttf");

        tBar = (Toolbar)findViewById(R.id.action_toolbar);
        toolbar_title = (TextView) tBar.findViewById(R.id.toolbar_title);

        toolbar_title.setText("WHAT'S NEW");
        toolbar_title.setTypeface(tf);
        toolbar_title.setTextColor(Color.parseColor("#666666"));

        tBar.setNavigationIcon(getResources().getDrawable(R.drawable.back_new));
        tBar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), Home.class);
                //intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();
            }
        });


        swipeView = (SwipeRefreshLayout) findViewById(R.id.swipe_view);
        swipeView.setOnRefreshListener(this);
        swipeView.setColorSchemeColors(Color.GREEN, Color.BLUE, Color.RED);
        swipeView.setDistanceToTriggerSync(20);// in dips
        swipeView.setSize(SwipeRefreshLayout.DEFAULT);// LARGE also can be used



        swipeView.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {



                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {


                        SwipeJson sjson = new SwipeJson();
                        sjson.execute();

                        Log.e("SwipeList", "" + swipeList);


                        if (swipeList.isEmpty()) {

                            swipeView.setRefreshing(false);

                        } else {

                            mAnnouncementAdapter = new AnnouncementAdapter(
                                    WhatsNewActivity.this, swipeList,
                                    WhatsNewActivity.this);
                            lv.setAdapter(mAnnouncementAdapter);
                            swipeList = null;
                            swipeView.setRefreshing(false);

                        }

                    }
                }, 3000);



            }
        });

        cd = new ConnectionDetector(WhatsNewActivity.this);

        Progress = new ProgressDialog(WhatsNewActivity.this);

        lv = getListView();

        datasource = new MyContactDataSource(WhatsNewActivity.this);
        datasource.open();

        if (cd.isConnectingToInternet()) {

            NotificationTask nt = new NotificationTask();
            nt.execute();

        } else {
            // lodePreference();
            Toast toast = Toast.makeText(getApplicationContext(),
                    "No internet connection", Toast.LENGTH_SHORT);
            toast.setGravity(Gravity.CENTER, 0, 0);
            toast.show();

            offlineList = datasource.getContatcs();

            Log.d("size", offlineList.size() + " " + offlineList.toString());

            mAnnouncementAdapter = new AnnouncementAdapter(
                    WhatsNewActivity.this, offlineList,
                    WhatsNewActivity.this);
            lv.setAdapter(mAnnouncementAdapter);
            lv.requestLayout();

        }
    }

	/* Notification message From web to list view */

    @Override
	public boolean onOptionsItemSelected(MenuItem item) {
    	switch (item.getItemId()) {
        case android.R.id.home:
            // app icon in action bar clicked; go home
            Intent intent = new Intent(this, Home.class);
            startActivity(intent);
            finish();
            
        	
            return true;
        default:
            return super.onOptionsItemSelected(item);
    }
	}

    @Override
    public void onRefresh() {

        swipeView.postDelayed(new Runnable() {
            @Override
            public void run() {

            }
        },1000);

    }

    public void refreshSwipe() {

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {


                lv.setAdapter(null);
                mAnnouncementAdapter = new AnnouncementAdapter(
                        WhatsNewActivity.this, mylist,
                        WhatsNewActivity.this);
                lv.setAdapter(mAnnouncementAdapter);
                swipeView.setRefreshing(false);
            }
        },1000);



    }


    Handler handler = new Handler() {
        public void handleMessage(android.os.Message msg) {

            if (refreshToggle) {
                refreshToggle = false;

                Log.e("Under false refresh","PullToREfresh");

                mAnnouncementAdapter = new AnnouncementAdapter(
                        WhatsNewActivity.this, mylist,
                        WhatsNewActivity.this);




            } else {
                refreshToggle = true;
                Log.e("Under true refresh","PullToREfresh");
                /*datasource = new MyContactDataSource(WhatsNewActivity.this);
                datasource.open();
                offlineList = datasource.getContatcs();

                Log.d("size", offlineList.size() + " " + offlineList.toString());

                mAnnouncementAdapter = new AnnouncementAdapter(
                        WhatsNewActivity.this, offlineList,
                        WhatsNewActivity.this);*/

                mAnnouncementAdapter = new AnnouncementAdapter(
                        WhatsNewActivity.this, mylist,
                        WhatsNewActivity.this);




            }
            lv.setAdapter(mAnnouncementAdapter);

            swipeView.postDelayed(new Runnable() {

                @Override
                public void run() {
                    Toast.makeText(getApplicationContext(),
                            "Refreshed", Toast.LENGTH_SHORT).show();
                    swipeView.setRefreshing(false);
                }
            }, 1000);
        };
    };

    public class NotificationTask extends AsyncTask<Void, String, String> {

        @Override
        protected void onPreExecute() { // TODO Auto-generated method stub
            super.onPreExecute();
            Progress.setMessage("Fetching Updates...");
            Progress.show();
            Progress.setCancelable(false);
        }

        @Override
        protected String doInBackground(Void... params) {

            // "http://www.mobioapp.net/apps/northend/messages_json.php"
            jParser = new JSONParser();
            json = jParser.getJSONFromUrl(URLs.ALL_ANNOUNCEMENT_CURRENT_OFFERS);

            if(json == null){
                runOnUiThread(new Runnable() {
                    public void run() {
                        Toast.makeText(WhatsNewActivity.this,
                                "No News",
                                Toast.LENGTH_SHORT).show();
                    }
                });
            }else {
                Log.e("JSON_OF_Whats_New", "" + json);
                System.out.println("JSON:::" + json.toString());

                if (datasource.ifDbAvailable() != 0) {
                    datasource.delete_prevDB();
                }

                try {
                    // Getting Array of Contacts
                    notifications = json.getJSONArray("messages");
                    System.out.println("JSON:::" + notifications.toString());
                    // looping through All Contacts
                    if (notifications.length() == 0) {
                        runOnUiThread(new Runnable() {
                            public void run() {
                                Toast.makeText(WhatsNewActivity.this,
                                        "There is no new update available",
                                        Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                    for (int i = 0; i < notifications.length(); i++) {
                        JSONObject c = notifications.getJSONObject(i);

                        // Storing each json item in variable
                        id = c.getString("id");
                        title = c.getString("title");
                        details = c.getString("details");
                        created_at = c.getString("created_at");
                        updated_at = c.getString("updated_at");
                        human_date = c.getString("human_date");
                        thumbs = c.getString("thumbs");
                        medium = c.getString("medium");
                        full = c.getString("full");
                        // saveTodatabase();

                        Log.e("title", title);

                        map = new HashMap<String, String>();
                        map.put("id", id);
                        map.put("title", title);
                        map.put("details", details);
                        map.put("created_at", created_at);
                        map.put("updated_at", updated_at);
                        map.put("human_date", human_date);
                        map.put("thumbs", thumbs);
                        map.put("medium", medium);
                        map.put("full", full);
                        Log.e("map", map.toString());
                        mylist.add(map);
                        Log.e("List", mylist.toString());

                        // savePreference(title, time);
                    }

                    datasource.creareContacts(mylist);
                    datasource.close();
                } catch (JSONException e) {
                    e.printStackTrace();
                }

            }

            return null;
        }

        @SuppressLint("ShowToast")
        @Override
        protected void onPostExecute(String result) {
            // TODO Auto-generated method stub
            super.onPostExecute(result);
            Progress.dismiss();

            try {

                if (mylist != null) {
                    if (mylist.size() > 0) {

                        mAnnouncementAdapter = new AnnouncementAdapter(
                                WhatsNewActivity.this, mylist,
                                WhatsNewActivity.this);
                        lv.setAdapter(mAnnouncementAdapter);



                    }
                }

                else {
                    Toast toast = Toast.makeText(getApplicationContext(),
                            "Nothing New!", Toast.LENGTH_SHORT);
                    toast.setGravity(Gravity.CENTER, 0, 0);
                    toast.show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(this, Home.class);
        startActivity(intent);
        finish();
    }
}
