package com.mobioapp.mitsubishi;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;

public class Splash extends Activity {
    MediaPlayer mySong;

	private final int SPLASH_DISPLAY_LENGTH = 2000;
	
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
        //getActionBar().hide();
		setContentView(R.layout.splash2);
        mySong=MediaPlayer.create(Splash.this,R.raw.car_engine);
        mySong.start();
		
		
		
		new Handler().postDelayed(new Runnable(){
            @Override
            public void run() {
                /* Create an Intent that will start the Menu-Activity. */
                Intent mainIntent = new Intent(Splash.this,Home.class);
                Splash.this.startActivity(mainIntent);
                Splash.this.finish();
            }
        }, SPLASH_DISPLAY_LENGTH);
    }

    @Override
    protected void onPause() {
        super.onPause();
        mySong.release();
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();


        int status = GooglePlayServicesUtil.isGooglePlayServicesAvailable(getBaseContext());

        // Showing status
        if(status==ConnectionResult.SUCCESS)
            Log.e("Play Service is Updated","Google Play Services are available");
        else{

            Log.e("Play Service is not Updated", "Google Play Services are not available");
            int requestCode = 10;
            Dialog dialog = GooglePlayServicesUtil.getErrorDialog(status, this, requestCode);
            dialog.show();
        }
    }
}
	
	
	


