package com.mobioapp.mitsubishi;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.support.v7.app.ActionBarActivity;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class Home extends ActionBarActivity implements OnClickListener{

    ImageView Cars, New, Service, req, us, feedback , talk_us;
    Button web, face, twit, link;
    Intent click_event;
    Toolbar tBar;
    TextView toolbar_title;
    Typeface button_text_typeface;
    Typeface tf;
    Activity act;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // TODO Auto-generated method stub
            super.onCreate(savedInstanceState);



        act = this;
        Display display = getWindowManager().getDefaultDisplay();
        int width = display.getWidth();

        if(width == 800){

            setContentView(R.layout.home_tab);

        }else{

            setContentView(R.layout.home);

        }

        Log.e("Device Width", "" + width);



        tf = Typeface.createFromAsset(getAssets(), "font/BebasNeue Bold.ttf");

        tBar = (Toolbar)findViewById(R.id.action_toolbar);
        toolbar_title = (TextView) tBar.findViewById(R.id.toolbar_title);

        /*Spannable text = new SpannableString("MITSUBISHI");
        text.setSpan(new com.example.mitsubishicar.utility.TypefaceSpan(Home.this, "BebasNeue Bold.ttf"), 0, text.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        text.setSpan(new ForegroundColorSpan(Color.parseColor("#666666")), 0, text.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);*/

        toolbar_title.setText("MITSUBISHI");
        toolbar_title.setTypeface(tf);
        toolbar_title.setTextColor(Color.parseColor("#666666"));


        button_text_typeface = Typeface.createFromAsset(getAssets(), "font/BebasNeue Bold.ttf");

        //Initialization
            Cars = (ImageView) findViewById(R.id.imagesales);
            New = (ImageView) findViewById(R.id.imagenew);
            Service = (ImageView) findViewById(R.id.imageservice);
            feedback = (ImageView) findViewById(R.id.imageViewFeedBack);
            us = (ImageView) findViewById(R.id.imageViewus);
            talk_us = (ImageView) findViewById(R.id.imageViewTalkus);

            web = (Button) findViewById(R.id.buttonweb);
            face = (Button) findViewById(R.id.buttonface);
            twit = (Button) findViewById(R.id.buttontwit);
            link = (Button) findViewById(R.id.buttonlink);
            //ib = (ImageButton) findViewById(R.id.float_image_button);


        //set Type face for Button Text


            web.setTypeface(button_text_typeface);
            face.setTypeface(button_text_typeface);
            twit.setTypeface(button_text_typeface);
            link.setTypeface(button_text_typeface);



        //ClickListener
            Cars.setOnClickListener(this);
            New.setOnClickListener(this);
            //ib.setOnClickListener(this);
            us.setOnClickListener(this);
            feedback.setOnClickListener(this);
            Service.setOnClickListener(this);
            web.setOnClickListener(this);
            twit.setOnClickListener(this);
            face.setOnClickListener(this);
            link.setOnClickListener(this);
            talk_us.setOnClickListener(this);


    }

    @Override
    public void onBackPressed() {
        // TODO Auto-generated method stub
            super.onBackPressed();
            this.finish();
    }


    public void selectAvailAbleLocation() {

        Rect displayRectangle = new Rect();
        Window window = act.getWindow();
        window.getDecorView().getWindowVisibleDisplayFrame(
                displayRectangle);
        LayoutInflater inflater = LayoutInflater
                .from(act);
        View builderView = inflater.inflate(
                R.layout.hotline_layout, null);
        builderView.setMinimumWidth((int) (displayRectangle.width() * 0.2f));
        builderView.setMinimumHeight((int) (displayRectangle.height() * 0.2f));
        AlertDialog.Builder builder = new AlertDialog.Builder(
                act);
        builder.setView(builderView);
        final AlertDialog alert = builder.create();

        alert.setCancelable(true);
        alert.setCanceledOnTouchOutside(true);

        Button branchOne, branchTow, branchThree;

        //TextView contact_us = (TextView) builderView.findViewById(R.id.sbranch);

        branchOne = (Button) builderView
                .findViewById(R.id.buttonbranchOne);

        branchTow = (Button) builderView
                .findViewById(R.id.buttonbranchTow);

                /*branchThree = (Button) builderView
                        .findViewById(R.id.buttonbranchThree);*/


        branchOne.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                Intent i = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:(+880)1755667707"));
                startActivity(i);
                alert.dismiss();
            }
        });

        branchTow.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                Intent i = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:(+880)1755667707"));
                startActivity(i);
                alert.dismiss();
            }
        });

               /* branchThree.setOnClickListener(new View.OnClickListener() {

                    @Override
                    public void onClick(View v) {
                        changeLatLong(2);
                        alert.dismiss();
                    }
                });*/

        alert.show();
    }

    @Override
    public void onClick(View v) {


            switch (v.getId()){

                case R.id.imagesales:
                    click_event = new Intent(Home.this, Cars.class);
                    startActivity(click_event);
                    finish();
                    break;

                case R.id.imagenew:
                    click_event = new Intent(Home.this, WhatsNewFragment.class);
                    startActivity(click_event);
                    //finish();
                    break;

                case R.id.imageViewTalkus:
                    selectAvailAbleLocation();
                    break;


               /* case R.id.float_image_button:
                    click_event = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:(+880)27271999"));
                    startActivity(click_event);
                    break;*/

                case  R.id.imageViewus:
                    click_event = new Intent(Home.this, AboutUs.class);
                    startActivity(click_event);
                    finish();
                    break;

                case  R.id.imageservice:
                    click_event = new Intent(Home.this, Services.class);
                    startActivity(click_event);
                    finish();
                    break;

                case  R.id.imageViewFeedBack:
                    click_event = new Intent(Home.this, FeedBackAct.class);
                    startActivity(click_event);
                    finish();
                    break;

                case  R.id.buttonweb:
                    click_event = new Intent(Home.this, FaceTwit.class);
                    click_event.putExtra("web", "http://www.mitsubishi-motors.com/");
                    click_event.putExtra("webbar","WEBSITE");
                    startActivity(click_event);
                    break;

                case  R.id.buttonface:
                    click_event = new Intent(Home.this, FaceTwit.class);
                    click_event.putExtra("face", "https://www.facebook.com/Mitsubishi");
                    click_event.putExtra("webbar","FACEBOOK");
                    startActivity(click_event);
                    break;

                case  R.id.buttontwit:
                    click_event = new Intent(Home.this, FaceTwit.class);
                    click_event.putExtra("twitter", "https://twitter.com/mitsucars");
                    click_event.putExtra("webbar","TWITTER");
                    startActivity(click_event);
                    break;

                case  R.id.buttonlink:
                    click_event = new Intent(Home.this, FaceTwit.class);
                    click_event.putExtra("link", "https://www.linkedin.com/company/mitsubishi-corporation");
                    click_event.putExtra("webbar","LINKEDIN");
                    startActivity(click_event);
                    break;


                default:
                    break;



        }
    }
}
