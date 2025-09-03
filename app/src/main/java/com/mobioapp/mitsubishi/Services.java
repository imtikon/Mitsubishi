package com.mobioapp.mitsubishi;

import android.annotation.SuppressLint;
import android.app.ActionBar;
import android.app.ActionBar.Tab;
import android.app.FragmentTransaction;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.support.design.widget.TabLayout;
import android.support.v4.app.FragmentActivity;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

public class Services extends FragmentActivity implements ActionBar.TabListener {


    private ViewPager viewPager;
    private TabServiceAdapter serAdapter;
    Toolbar tBar;
    TextView toolbar_title;
    Typeface tf;
    TabLayout tabLayout;

    @SuppressLint("NewApi")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // TODO Auto-generated method stub
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_service);
        //set Font for Toolbar Title
        tf = Typeface.createFromAsset(getAssets(), "font/BebasNeue Bold.ttf");
        //set toolbar
        tBar = (Toolbar) findViewById(R.id.action_toolbar);

        //Spannable text = new SpannableString("SERVICES");
        //text.setSpan(new com.example.mitsubishicar.utility.TypefaceSpan(Services.this, "BebasNeue Bold.ttf"), 0, text.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
        //text.setSpan(new ForegroundColorSpan(Color.parseColor("#666666")), 0, text.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
        toolbar_title = (TextView) tBar.findViewById(R.id.toolbar_title);
        toolbar_title.setText("SERVICES");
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


        //initialize view pager and tab layout
        viewPager = (ViewPager) findViewById(R.id.pagerservice);
        tabLayout = (TabLayout) findViewById(R.id.tablayout);
        serAdapter = new TabServiceAdapter(getSupportFragmentManager());
        viewPager.setAdapter(serAdapter);
        tabLayout.setupWithViewPager(viewPager);
        changeTabsFont();


        ImageView im = (ImageButton) findViewById(R.id.float_image_button);
        im.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub

                Intent i = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:(+880)1683888888"));
                startActivity(i);

            }
        });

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
    public void finish() {
        // TODO Auto-generated method stub
        super.finish();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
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


}
