package com.mobioapp.mitsubishi;

import android.app.ActionBar;
import android.app.Activity;
import android.app.ProgressDialog;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.media.MediaPlayer.OnPreparedListener;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.VideoView;

public class VideoLandscape extends Activity {

    MediaController mc;
    private int position = 1;
    private static ProgressDialog progressDialog;
    String title;
    ProgressDialog Progress;
    ActionBar actionBar;
    Toolbar tBar;
    TextView toolbar_title;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // TODO Auto-generated method stub
        super.onCreate(savedInstanceState);
        setContentView(R.layout.videolandscape);


        title = getIntent().getStringExtra("title");

        tBar = (Toolbar)findViewById(R.id.action_toolbar);
        toolbar_title = (TextView) tBar.findViewById(R.id.toolbar_title);
        //setSupportActionBar(tBar);
        //tBar.setLogo(R.drawable.logo_resize);

        Spannable text = new SpannableString(title + " Video");
        text.setSpan(new com.mobioapp.mitsubishi.utility.TypefaceSpan(VideoLandscape.this, "BebasNeue Bold.ttf"), 0, text.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
        text.setSpan(new ForegroundColorSpan(Color.parseColor("#666666")), 0, text.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);

        toolbar_title.setText(text);

        /*actionBar = getActionBar();
        actionBar.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#1F262E")));
        actionBar.setTitle(title);
        Spannable text = new SpannableString(actionBar.getTitle());
        text.setSpan(new ForegroundColorSpan(Color.WHITE), 0, text.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
        actionBar.setTitle(text);
        actionBar.setIcon(getResources().getDrawable(R.drawable.top_bar_logo));*/

        Progress = new ProgressDialog(VideoLandscape.this);
        progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Loading");


        final VideoView vv = (VideoView) findViewById(R.id.videoViewland);



        mc = new MediaController(this);
        if (savedInstanceState != null) {
            position = savedInstanceState.getInt("position");
        }

        int positionn = getIntent().getIntExtra("pos", -1);
        vv.setVideoPath(MitsuBishiApp.jsonListVideo.get(positionn).getSubcat_details_video_videourl().toString());
        vv.setMediaController(mc);
        vv.start();
        progressDialog.show();


        vv.setOnPreparedListener(new OnPreparedListener() {

            @Override
            public void onPrepared(MediaPlayer mp) {
                // TODO Auto-generated method stub
                progressDialog.dismiss();
            }
        });


        vv.setOnTouchListener(new OnTouchListener() {


            @Override
            public boolean onTouch(View v, MotionEvent event) {
                if (vv.isPlaying()) {
                    vv.pause();
                    position = vv.getCurrentPosition();
                    return false;
                } else {
                    vv.seekTo(position);
                    vv.start();
                    return false;
                }
            }
        });

        vv.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mediaPlayer) {
                VideoLandscape.this.finish();
            }
        });


    }

}
