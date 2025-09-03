package com.mobioapp.mitsubishi;

import android.app.ProgressDialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.support.design.widget.TabLayout;
import android.support.v4.app.FragmentActivity;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.Toolbar;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.annotation.SuppressLint;
import android.app.ActionBar;
import android.app.ActionBar.Tab;
import android.app.FragmentTransaction;
import android.content.Intent;
import android.widget.TextView;
import android.widget.Toast;


import com.mobioapp.mitsubishi.utility.ConnectionDetector;
import com.mobioapp.mitsubishi.utility.JSONParser;
import com.mobioapp.mitsubishi.utility.MyJavaDataSource;
import com.mobioapp.mitsubishi.utility.URLs;
import com.mobioapp.mitsubishi.utility.Url;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class Cars extends FragmentActivity implements ActionBar.TabListener {

    private ViewPager viewPager;
    private TabCarsAdapter carsAdapter;
    Toolbar tBar;
    TextView toolbar_title;


    private MyJavaDataSource javaSource;

    ImageButton im;
    ConnectionDetector cd;
    ProgressDialog Progress;
    JSONParser jParser;
    JSONObject json, final_json_obj;
    JSONArray notifications = null;
    public static JSONObject jObject_0, mpv_obj, suv_obj, pickup_obj;
    SharedPreferences prefs;
    String total_json_list;
    Url url;
    ArrayList<Url> userList = new ArrayList<Url>();
    Typeface tf;
    TabLayout tabLayout;

    @SuppressLint("NewApi")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // TODO Auto-generated method stub
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_cars);

        tf = Typeface.createFromAsset(getAssets(), "font/BebasNeue Bold.ttf");


        tBar = (Toolbar) findViewById(R.id.action_toolbar);
        toolbar_title = (TextView) tBar.findViewById(R.id.toolbar_title);

        /*Spannable text = new SpannableString("SALES");
        text.setSpan(new com.example.mitsubishicar.utility.TypefaceSpan(Cars.this, "BebasNeue Bold.ttf"), 0, text.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        text.setSpan(new ForegroundColorSpan(Color.parseColor("#666666")), 0, text.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);*/

        toolbar_title.setText("SALES");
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


        viewPager = (ViewPager) findViewById(R.id.pagercars);
        tabLayout = (TabLayout) findViewById(R.id.tablayout);

        url = new Url();
        javaSource = new MyJavaDataSource(Cars.this);
        javaSource.open();

        cd = new ConnectionDetector(Cars.this);
        prefs = this.getSharedPreferences("json_list", MODE_PRIVATE);
        Progress = new ProgressDialog(Cars.this);

        if (cd.isConnectingToInternet()) {

            NotificationTask nt = new NotificationTask();
            nt.execute();


        } else {


            Toast toast = Toast.makeText(getApplicationContext(),
                    "No internet connection", Toast.LENGTH_SHORT);
            toast.setGravity(Gravity.CENTER, 0, 0);
            toast.show();


            fetchApplicationData();

        }


        im = (ImageButton) findViewById(R.id.float_image_button);
        im.setOnClickListener(new OnClickListener() {

            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub

                Intent i = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:(+880)1755667707"));
                startActivity(i);

            }
        });


    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                // app icon in action bar clicked; go home
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(this, Home.class);
        startActivity(intent);
        finish();
    }


    private void changeTabsFont() {

        ViewGroup vg = (ViewGroup) tabLayout.getChildAt(0);
        int tabsCount = vg.getChildCount();
        for (int j = 0; j < tabsCount; j++) {
            ViewGroup vgTab = (ViewGroup) vg.getChildAt(j);
            int tabChildsCount = vgTab.getChildCount();
            for (int i = 0; i < tabChildsCount; i++) {
                View tabViewChild = vgTab.getChildAt(i);
                if (tabViewChild instanceof TextView) {
                    ((TextView) tabViewChild).setTypeface(tf, Typeface.NORMAL);
                }
            }
        }
    }


    public void fetchApplicationData() {


       /* prefs = this.getSharedPreferences("json_list", Activity.MODE_PRIVATE);
        total_json_list = prefs.getString("total_json_list", "not found");*/

        // System.out.println("JsonDB"+userList.toString());

        userList = javaSource.fetchAlldata();


        //
        if (userList.size() > 0) {
            total_json_list = userList.get(userList.size() - 1).getUrl_name();

            System.out.println("SharedPreference Saved Json::::" + total_json_list);
            if (total_json_list != null) {


                try {

                    final_json_obj = new JSONObject(total_json_list.replaceAll("\\\\", ""));


                    notifications = final_json_obj.getJSONArray("category");
                    System.out.println("JSON:::" + notifications.toString());
                    if (notifications.length() == 0) {
                        System.out.println("No update");
                    }


                    jObject_0 = notifications.getJSONObject(0);
                    System.out.println("jObject_0" + jObject_0.toString());
                    suv_obj = notifications.getJSONObject(1);
                    System.out.println("suv_obj" + suv_obj.toString());
                    mpv_obj = notifications.getJSONObject(2);
                    System.out.println("mpv_obj" + mpv_obj.toString());
                    pickup_obj = notifications.getJSONObject(3);
                    System.out.println("pickup_obj" + pickup_obj.toString());


                    carsAdapter = new TabCarsAdapter(getSupportFragmentManager());
                    viewPager.setAdapter(carsAdapter);
                    tabLayout.setupWithViewPager(viewPager);
                    changeTabsFont();


                } catch (JSONException e) {
                    e.printStackTrace();
                }


            } else {
                Toast.makeText(getApplicationContext(), "No Data!", Toast.LENGTH_SHORT).show();


            }

        } else {
            //Toast.makeText(getApplicationContext(), "No Data!", Toast.LENGTH_SHORT).show();

        }


        //

        javaSource.close();
        //System.out.println("SharedPreference Saved Json::::" + total_json_list);

    }

    @Override
    public void onTabReselected(Tab tab, FragmentTransaction ft) {
        // TODO Auto-generated method stub

    }

    @Override
    public void onTabSelected(Tab tab, FragmentTransaction ft) {
        // TODO Auto-generated method stub

    }

    @Override
    public void onTabUnselected(Tab tab, FragmentTransaction ft) {
        // TODO Auto-generated method stub
    }


    public class NotificationTask extends AsyncTask<Void, String, String> {


        @Override
        protected void onPreExecute() { // TODO Auto-generated method stub
            super.onPreExecute();
            Progress.setMessage("Loading, Please wait...");
            Progress.show();
            Progress.setCancelable(false);
        }


        @SuppressWarnings("null")
        @Override
        protected String doInBackground(Void... params) {

            jParser = new JSONParser();
            json = jParser.getJSONFromUrl(URLs.JSON_URL);

            return null;
        }


        protected void onPostExecute(String result) {
            // TODO Auto-generated method stub
            super.onPostExecute(result);
            Progress.dismiss();

            System.out.println("After saving data to shared:::" + json.toString());
            long l = javaSource.Insert(json.toString());

            //javaSource.close();

            fetchApplicationData();


        }


    }

}