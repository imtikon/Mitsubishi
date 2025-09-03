package com.mobioapp.mitsubishi.utility;

import android.annotation.SuppressLint;
import android.app.ActionBar;
import android.app.ProgressDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.widget.SwipeRefreshLayout;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.mobioapp.mitsubishi.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Created by rohan on 1/27/16.
 */
public class WhatsNewNotice extends Fragment implements SwipeRefreshLayout.OnRefreshListener {

    private SwipeRefreshLayout swipeView;
    boolean refreshToggle = true;

    ListView lv;
    HashMap<String, String> map;
    ArrayList<HashMap<String, String>> mylist;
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

    SwipeJson sjson;

    Boolean check_task = false;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View rootView = inflater.inflate(R.layout.activity_whats_new, container, false);
        return rootView;
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);



        swipeView = (SwipeRefreshLayout) view.findViewById(R.id.swipe_view);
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




                            NotificationTask nt = new NotificationTask();
                            nt.execute();


                        //sjson.execute();

                        Log.e("SwipeList from Mylist", "" + mylist);


                        if (mylist.isEmpty()) {

                            swipeView.setRefreshing(false);

                        } else {

                            mAnnouncementAdapter = new AnnouncementAdapter(
                                    getActivity(), mylist,
                                    getActivity());
                            lv.setAdapter(mAnnouncementAdapter);
                            mylist = null;
                            swipeView.setRefreshing(false);

                        }

                    }
                }, 3000);



            }
        });

        cd = new ConnectionDetector(getActivity());

        Progress = new ProgressDialog(getActivity());

        lv = (ListView) view.findViewById(R.id.list_whatsnew_notice);

        datasource = new MyContactDataSource(getActivity());
        datasource.open();

        if (cd.isConnectingToInternet()) {

            NotificationTask nt = new NotificationTask();
            nt.execute();


        } else {
            // lodePreference();
            Toast toast = Toast.makeText(getActivity(),
                    "No internet connection", Toast.LENGTH_SHORT);
            toast.setGravity(Gravity.CENTER, 0, 0);
            toast.show();

            offlineList = datasource.getContatcs();

            Log.d("size", offlineList.size() + " " + offlineList.toString());

            mAnnouncementAdapter = new AnnouncementAdapter(
                    getActivity(), offlineList,
                    getActivity());
            lv.setAdapter(mAnnouncementAdapter);
            lv.requestLayout();

        }


    }


    public class NotificationTask extends AsyncTask<Void, String, String> {

        @Override
        protected void onPreExecute() { // TODO Auto-generated method stub
            super.onPreExecute();

            if(check_task)
                {
            Progress.setMessage("Fetching Updates...");
            Progress.show();
            Progress.setCancelable(false);
            check_task = true;
                }
            else {



            }
        }

        @Override
        protected String doInBackground(Void... params) {


            mylist = new ArrayList<HashMap<String, String>>();
            // "http://www.mobioapp.net/apps/northend/messages_json.php"
            jParser = new JSONParser();
            json = jParser.getJSONFromUrl(URLs.ALL_ANNOUNCEMENT_NOTICE);

            if(json == null){
                getActivity().runOnUiThread(new Runnable() {
                    public void run() {
                        Toast.makeText(getActivity(),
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

                    mylist.clear();
                    // Getting Array of Contacts
                    notifications = json.getJSONArray("messages");
                    System.out.println("JSON:::" + notifications.toString());
                    // looping through All Contacts
                    if (notifications.length() == 0) {
                        getActivity().runOnUiThread(new Runnable() {
                            public void run() {
                                Toast.makeText(getActivity(),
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
                                getActivity(), mylist,
                                getActivity());
                        lv.setAdapter(mAnnouncementAdapter);



                    }
                }

                else {
                    Toast toast = Toast.makeText(getActivity(),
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
    public void onRefresh() {


        swipeView.postDelayed(new Runnable() {
            @Override
            public void run() {

            }
        },1000);

    }



}
