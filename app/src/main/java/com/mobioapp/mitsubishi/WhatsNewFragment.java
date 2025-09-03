package com.mobioapp.mitsubishi;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.support.design.widget.TabLayout;
import android.support.v4.app.FragmentActivity;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/**
 * Created by rohan on 1/27/16.
 */
public class WhatsNewFragment extends FragmentActivity {

    private ViewPager viewPager;
    private TabWhatsNewAdapter serAdapter;
    Toolbar tBar;
    TextView toolbar_title;
    Typeface tf;
    TabLayout tabLayout;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_whatsnew_final);
        //set Font for Toolbar Title
        tf = Typeface.createFromAsset(getAssets(), "font/BebasNeue Bold.ttf");
        //set toolbar
        tBar = (Toolbar) findViewById(R.id.action_toolbar_whatsnew);

        //Spannable text = new SpannableString("SERVICES");
        //text.setSpan(new com.example.mitsubishicar.utility.TypefaceSpan(Services.this, "BebasNeue Bold.ttf"), 0, text.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
        //text.setSpan(new ForegroundColorSpan(Color.parseColor("#666666")), 0, text.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
        toolbar_title = (TextView) tBar.findViewById(R.id.toolbar_title_whatsnew);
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


        //initialize view pager and tab layout
        viewPager = (ViewPager) findViewById(R.id.pagerservice_whatsnew);
        tabLayout = (TabLayout) findViewById(R.id.tablayout_whatsnew);
        serAdapter = new TabWhatsNewAdapter(getSupportFragmentManager());
        viewPager.setAdapter(serAdapter);
        tabLayout.setupWithViewPager(viewPager);
        changeTabsFont();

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
    public void onBackPressed() {
        super.onBackPressed();

    }

}
