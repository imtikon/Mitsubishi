package com.mobioapp.mitsubishi;


import android.annotation.SuppressLint;
import android.app.ActionBar;
import android.app.ActionBar.Tab;
import android.app.FragmentTransaction;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;

import android.os.Handler;
import android.support.design.widget.TabLayout;
import android.support.v4.app.FragmentActivity;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;

import com.bumptech.glide.Glide;
import com.mobioapp.mitsubishi.JsonData.DataClass;
import com.mobioapp.mitsubishi.JsonData.MPV;
import com.mobioapp.mitsubishi.JsonData.PICKUP;
import com.mobioapp.mitsubishi.JsonData.SUV;
import com.mobioapp.mitsubishi.utility.ConnectionDetector;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class MitsuBishiApp extends FragmentActivity implements ActionBar.TabListener, OnClickListener {


    int mFlipping = 0;

    private ViewPager viewPager;
    private TabAdapter mAdapter;
    private final Handler handler = new Handler();
    ProgressDialog Progress;
    ConnectionDetector cd;
    JSONArray notifications_subcat_id, notifications_subcat_details;
    public static JSONObject video_o, showroom_locator_object;
    public static JSONObject photo_o, photo_t, photo_th, photo_brochure;
    public static ArrayList<DataClass> jsonList = null;
    public static ArrayList<DataClass> jsonListImage = null;
    public static ArrayList<DataClass> jsonListSlide = null;
    public static ArrayList<DataClass> jsonListBrochure = null;
    public static ArrayList<DataClass> jsonListVideo = null;
    public static ArrayList<DataClass> jsonListShowroomLocation = null;
    Button y, r, bl, g, bla, gray, x, yy, z, op;

    ViewFlipper flipper;

    ImageButton im;
    ImageView imgMit;
    String sedan, suv;
    int p,pPickup;
    int  ii, pSuv, pMpv;
    LinearLayout layout;
    private GestureDetector mGestureDetector;
    TabLayout tabLayout;
    Typeface tf;
    Toolbar tBar;
    public static TextView toolbar_title;

    int buttonHeight,buttonWidth,buttonMarginLeft,buttonMarginRight,buttonmarginBottom;

    @SuppressLint("NewApi")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mitsu_bishi_app);


        tf = Typeface.createFromAsset(getAssets(), "font/BebasNeue Bold.ttf");

        suv = getIntent().getStringExtra("Title");
        sedan = getIntent().getStringExtra("Sedan");


        //try{

            tBar = (Toolbar)findViewById(R.id.action_toolbar_carDetails);

            toolbar_title = (TextView) tBar.findViewById(R.id.toolbar_title);

            toolbar_title.setText(suv);
            toolbar_title.setTypeface(tf);
            toolbar_title.setTextColor(Color.parseColor("#666666"));

        /*}catch (Exception e){

            e.printStackTrace();
        }
*/

        jsonList = new ArrayList<DataClass>();
        jsonListImage = new ArrayList<DataClass>();
        jsonListSlide = new ArrayList<DataClass>();
        jsonListBrochure = new ArrayList<DataClass>();
        jsonListVideo =  new ArrayList<DataClass>();
        jsonListShowroomLocation = new ArrayList<DataClass>();

        cd = new ConnectionDetector(MitsuBishiApp.this);


        Progress = new ProgressDialog(MitsuBishiApp.this);


        p = getIntent().getExtras().getInt("sedanpos", 0);
        pSuv = getIntent().getExtras().getInt("suvpos", 0);
        pMpv = getIntent().getExtras().getInt("mpvpos", 0);
        pPickup = getIntent().getExtras().getInt("pickuppos", 0);

        layout = (LinearLayout) findViewById(R.id.mitsubishiimglayout);


        imgMit = (ImageView) findViewById(R.id.mitsubishiImg);

        tabLayout = (TabLayout)findViewById(R.id.tablayout_carDetails);

        im = (ImageButton) findViewById(R.id.float_image_button);


        im.setOnClickListener(new OnClickListener() {

            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub

                Intent i = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:(+880)1755667707"));
                startActivity(i);

            }
        });



        buttonHeight = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 60, getResources().getDisplayMetrics());
        buttonWidth = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 60, getResources().getDisplayMetrics());
        buttonMarginLeft = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 10, getResources().getDisplayMetrics());
        buttonMarginRight = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 10, getResources().getDisplayMetrics());
        buttonmarginBottom = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 8, getResources().getDisplayMetrics());

        NotificationTask nt = new NotificationTask();
        nt.execute();


        CustomGestureDetector customGestureDetector = new CustomGestureDetector();
        mGestureDetector = new GestureDetector(this, customGestureDetector);




        //try{

            // Initilization
            viewPager = (ViewPager) findViewById(R.id.pager);
            //actionBar = getActionBar();
            mAdapter = new TabAdapter(getSupportFragmentManager());

            viewPager.setAdapter(mAdapter);
            tabLayout.setupWithViewPager(viewPager);
            changeTabsFont();

       /* }catch (Exception e){

            e.printStackTrace();

        }*/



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




    @Override
    public boolean onTouchEvent(MotionEvent event) {


        mGestureDetector.onTouchEvent(event);

        return super.onTouchEvent(event);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.mitsu_bishi_app, menu);
        return true;
    }

    class CustomGestureDetector extends GestureDetector.SimpleOnGestureListener {
        @Override
        public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {

            return super.onFling(e1, e2, velocityX, velocityY);
        }
    }

    @Override
    public void onTabReselected(Tab tab, FragmentTransaction ft) {
        // TODO Auto-generated method stub

    }

    @Override
    public void onTabSelected(Tab tab, FragmentTransaction ft) {

        //viewPager.setCurrentItem(tab.getPosition());

    }

    @Override
    public void onTabUnselected(Tab tab, FragmentTransaction ft) {
        // TODO Auto-generated method stub

    }

    @Override
    public void onClick(View v) {


        switch (v.getId()) {

        }


    }


    @Override
    protected void onResume() {
        super.onResume();

    }

    public class NotificationTask extends AsyncTask<Void, String, String> {


        @Override
        protected void onPreExecute() { // TODO Auto-generated method stub
            super.onPreExecute();

        }


        @Override
        protected String doInBackground(Void... params) {

            JSONObject jObject_1 = null;

            JSONArray sedan_155 = Caller.notifications2;
            JSONArray suv_155 = SUV.notifications2;
            JSONArray mpv_155 = MPV.notifications2;
            JSONArray pickup_155 = PICKUP.notifications2;
            try {


                if (sedan.contentEquals("Sedan")) {

                    System.out.println("sedan_" + sedan);

                    jObject_1 = sedan_155.getJSONObject(p);

                } else if (sedan.contentEquals("SUV")) {

                    System.out.println("suv" + sedan);
                    jObject_1 = suv_155.getJSONObject(pSuv);

                }

                else if (sedan.contentEquals("MPV")) {

                    System.out.println("mpv" + sedan);
                    jObject_1 = mpv_155.getJSONObject(pMpv);

                }

                else if (sedan.contentEquals("PICKUP")) {

                    System.out.println("Pickup" + sedan);
                    jObject_1 = pickup_155.getJSONObject(pPickup);

                }

                jsonListShowroomLocation = new ArrayList<>();


                JSONObject details_obj;

                JSONArray details_array, details_array_photo, details_array_quickspec, details_array_slide, details_array_brochure ,details_array_showroom_location;

                details_obj = jObject_1.getJSONObject("details");


                details_array = details_obj.getJSONArray("video");
                details_array_quickspec = details_obj.getJSONArray("quickspec");
                details_array_photo = details_obj.getJSONArray("photo_gallery");
                details_array_slide = details_obj.getJSONArray("slide");
                details_array_brochure = details_obj.getJSONArray("download_brochure");
                details_array_showroom_location = details_obj.getJSONArray("showroom_locator");


                for(int m = 0; m< details_array_showroom_location.length();m++){


                    showroom_locator_object = details_array_showroom_location.getJSONObject(m);
                    String title = showroom_locator_object.getString("title");
                    String details = showroom_locator_object.getString("details");
                    String lat = showroom_locator_object.getString("lat");
                    String long_location = showroom_locator_object.getString("long");


                    System.out.println("Showroom Location " + details);


                    DataClass dc = new DataClass();
                    dc.setShowroom_title(title);
                    dc.setShowroom_details(details);
                    dc.setShowroom_lat(lat);
                    dc.setShowroom_long(long_location);
                    jsonListShowroomLocation.add(dc);

                }





                for(int m = 0; m< details_array.length();m++) {


                    video_o = details_array.getJSONObject(m);
                    String image = video_o.getString("image");
                    String video_url = video_o.getString("video_url");
                    DataClass dc = new DataClass();
                    dc.setSubcat_details_video_image(image);
                    dc.setSubcat_details_video_videourl(video_url);
                    jsonListVideo.add(dc);

                }


                for (int m = 0; m < details_array_quickspec.length(); m++) {



                    photo_t = details_array_quickspec.getJSONObject(m);

                    String title = photo_t.getString("tilte");
                    String details = photo_t.getString("details");


                    Log.e("Length of Quickspace",""+details);

                    DataClass dc = new DataClass();

                    dc.setSubcat_details_quickspec_title(title);
                    dc.setSubcat_details_quickspec_details(details);
                    jsonList.add(dc);

                }

                Log.e("Length of Quickspace",""+details_array_quickspec.length());


                for (int m = 0; m < details_array_brochure.length(); m++) {


                    photo_brochure = details_array_brochure.getJSONObject(m);

                    String download_title = photo_brochure.getString("title");
                    String download_link = photo_brochure.getString("download_link");

                    DataClass dc = new DataClass();

                    dc.setSubcat_details_brochure_title(download_title);
                    dc.setSubcat_details_brochure_download_link(download_link);
                    jsonListBrochure.add(dc);

                }


                for (int n = 0; n < details_array_slide.length(); n++) {


                    photo_th = details_array_slide.getJSONObject(n);

                    String Slide_Image = photo_th.getString("images");
                    String Slide_Color = photo_th.getString("color");

                    System.out.println("Slide Image " + Slide_Image);

                    DataClass dc = new DataClass();

                    dc.setSubcat_details_slide_image(Slide_Image);
                    dc.setSubcat_details_slide_color(Slide_Color);
                    jsonListSlide.add(dc);

                }


                for (int l = 0; l < details_array_photo.length(); l++) {

                    photo_o = details_array_photo.getJSONObject(l);


                    String thumb_image = photo_o.getString("thumbnail_img");
                    String big_image = photo_o.getString("big_img");

                    System.out.println("Imagggggggggggg: " + thumb_image);

                    DataClass dc = new DataClass();

                    dc.setSubcat_photo_gallery_thumb_img(thumb_image);
                    dc.setSubcat_photo_gallery_big_img(big_image);

                    jsonListImage.add(dc);


                }



            } catch (JSONException e) {
                e.printStackTrace();
            }


            return null;
        }


        protected void onPostExecute(String result) {
            // TODO Auto-generated method stub
            super.onPostExecute(result);
            Progress.dismiss();



            //Button tv[] = new Button[jsonListSlide.size()];
            Button b;

            LinearLayout.LayoutParams ll = new LinearLayout.LayoutParams(120, 50);

            ViewGroup.MarginLayoutParams lm = (ViewGroup.MarginLayoutParams) layout.getLayoutParams();
           // ViewGroup.LayoutParams lview = layout.getLayoutParams();
            //lview.height = 120;
            //lview.width = 80;


            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(buttonWidth, buttonHeight);
            layoutParams.setMargins(buttonMarginLeft, 0, buttonMarginRight, 2);



            lm.width = 130;
            lm.height = 90;
            lm.setMargins(5,5,5,5);
            lm.rightMargin += 20;

            //lm.setMargins(15, 0, 10, 0);

            //ll.setMargins(25, 0, 10, 0);
            //ll.setMargins(25, 0, 10, 0);


                Log.e("Slide Image in Zero Position",""+jsonListSlide.get(1).getSubcat_details_slide_image());

                Glide.with(MitsuBishiApp.this).load(jsonListSlide.get(1).getSubcat_details_slide_image()).placeholder(R.drawable.s2).error(R.drawable.s2).into(imgMit);

                //Glide.with(MitsuBishiApp.this).load()
            for (ii = 0; ii < jsonListSlide.size(); ii++) {


                final int j = ii;


                b = new Button(MitsuBishiApp.this);
                b.setBackgroundColor(Color.parseColor(jsonListSlide.get(ii).getSubcat_details_slide_color()));
                b.setLayoutParams(layoutParams);


                b.setOnClickListener(new OnClickListener() {
                    @Override
                    public void onClick(View view) {

                        Glide.with(MitsuBishiApp.this).load(jsonListSlide.get(j).getSubcat_details_slide_image()).into(imgMit);
                        imgMit.invalidate();

                    }
                });

                layout.addView(b);


            }


        }

    }
}