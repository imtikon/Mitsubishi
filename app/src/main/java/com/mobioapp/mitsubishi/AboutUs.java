package com.mobioapp.mitsubishi;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class AboutUs extends Activity{

    ActionBar bar;
    Toolbar tBar;
    TextView toolbar_title;
    ImageView toolbar_icon;
    Typeface tf;

    TextView txt_one,txt_two,txt_three,txt_four;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
		setContentView(R.layout.splash);

        tf = Typeface.createFromAsset(getAssets(), "font/BebasNeue Bold.ttf");

        tBar = (Toolbar)findViewById(R.id.action_toolbar);
        toolbar_title = (TextView) tBar.findViewById(R.id.toolbar_title);

        toolbar_title.setText("ABOUT RANGS");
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


        txt_one = (TextView) findViewById(R.id.about_text_one);
        txt_two = (TextView) findViewById(R.id.about_text_two);
        txt_three = (TextView) findViewById(R.id.about_text_three);
        txt_four = (TextView) findViewById(R.id.about_text_four);

        txt_one.setTypeface(tf);
        txt_two.setTypeface(tf);
        txt_three.setTypeface(tf);
        txt_four.setTypeface(tf);

		
	}

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                // app icon in action bar clicked; go home
                Intent intent = new Intent(this, Home.class);
                //intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();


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
