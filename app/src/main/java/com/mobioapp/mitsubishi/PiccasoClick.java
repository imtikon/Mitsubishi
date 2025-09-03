package com.mobioapp.mitsubishi;

import java.util.ArrayList;

import com.mobioapp.mitsubishi.JsonData.DataClass;
import com.squareup.picasso.Picasso;
import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.support.v4.view.PagerAdapter;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.Toolbar;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;

public class PiccasoClick extends Activity {


    ViewFlipper flipper;

    ImageView im;

    private GestureDetector mGestureDetector;

    ViewPager mViewPager;

    String title;
    ActionBar actionBar;
    Toolbar tBar;
    TextView toolbar_title;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // TODO Auto-generated method stub
        super.onCreate(savedInstanceState);
        setContentView(R.layout.imgpiccaso);

        title = getIntent().getStringExtra("title");


        title = getIntent().getStringExtra("title");

        tBar = (Toolbar)findViewById(R.id.action_toolbar);
        toolbar_title = (TextView) tBar.findViewById(R.id.toolbar_title);
        //setSupportActionBar(tBar);
        //tBar.setLogo(R.drawable.logo_resize);

        Spannable text = new SpannableString(title + " Gallery");
        text.setSpan(new com.mobioapp.mitsubishi.utility.TypefaceSpan(PiccasoClick.this, "BebasNeue Bold.ttf"), 0, text.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
        text.setSpan(new ForegroundColorSpan(Color.parseColor("#666666")), 0, text.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);

        toolbar_title.setText(text);

        /*actionBar = getActionBar();
        actionBar.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#1F262E")));
        actionBar.setTitle(title);
        Spannable text = new SpannableString(actionBar.getTitle());
        text.setSpan(new ForegroundColorSpan(Color.WHITE), 0, text.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
        actionBar.setTitle(text);


        actionBar.setIcon(getResources().getDrawable(R.drawable.top_bar_logo));*/


        CustomPagerAdapter mCustomPagerAdapter = new CustomPagerAdapter(PiccasoClick.this,MitsuBishiApp.jsonListImage);

        mViewPager = (ViewPager) findViewById(R.id.pagerPiccaso);
        mViewPager.setAdapter(mCustomPagerAdapter);


        im = (ImageView) findViewById(R.id.imageViewpiccaso);

        int position = getIntent().getIntExtra("pos", -1);

        if (position != -1) {

            Picasso.with(PiccasoClick.this).load(MitsuBishiApp.jsonListImage.get(position).getSubcat_photo_gallery_big_img()).resize(200, 200)
                    .centerCrop().into(im);

        }


        CustomGestureDetector customGestureDetector = new CustomGestureDetector();
        mGestureDetector = new GestureDetector(this, customGestureDetector);
        mViewPager.setCurrentItem(position);

    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        return super.onTouchEvent(event);
    }

    class CustomGestureDetector extends GestureDetector.SimpleOnGestureListener {
        @Override
        public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {

            // Swipe left (next)
            if (e1.getX() > e2.getX()) {
                flipper.showNext();
            }

            // Swipe right (previous)
            if (e1.getX() < e2.getX()) {
                flipper.showPrevious();
            }

            return super.onFling(e1, e2, velocityX, velocityY);
        }


    }



    class CustomPagerAdapter extends PagerAdapter{

        Context mContext;
        LayoutInflater mLayoutInflater;
        ArrayList<DataClass> jsonlist;
        public CustomPagerAdapter(Context context,ArrayList<DataClass> jsonlist) {
            this.mContext = context;
            mLayoutInflater = (LayoutInflater) mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            this.jsonlist = jsonlist;
        }

        @Override
        public int getCount() {
            return jsonlist.size();
        }

        @Override
        public boolean isViewFromObject(View view, Object object) {
            return view == ((LinearLayout) object);
        }


        @Override
        public Object instantiateItem(ViewGroup container, int position) {
            View itemView = mLayoutInflater.inflate(R.layout.viewpagerimage, container, false);

            ImageView imageView = (ImageView) itemView.findViewById(R.id.viewpagerImageView);
            Picasso.with(mContext).load(jsonlist.get(position).getSubcat_photo_gallery_big_img()).into(imageView);
            container.addView(itemView);

            return itemView;
        }

        @Override
        public void destroyItem(ViewGroup container, int position, Object object) {
            container.removeView((LinearLayout) object);
        }
    }

}
