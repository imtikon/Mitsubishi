package com.mobioapp.mitsubishi;

import android.app.ActionBar;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;

public class FaceTwit extends Activity{

	
	WebView wv;
	ProgressDialog pd;
	ProgressDialog progressBar;
    ActionBar bar;
    Typeface tf;
    Toolbar tBar;
    TextView toolbar_title;
    String toolbar_text;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
		setContentView(R.layout.webview);


        tf = Typeface.createFromAsset(getAssets(), "font/BebasNeue Bold.ttf");

        toolbar_text = getIntent().getStringExtra("webbar");




        tBar = (Toolbar) findViewById(R.id.action_toolbar_web);
        toolbar_title = (TextView) tBar.findViewById(R.id.toolbar_title_web);

        /*Spannable text = new SpannableString("SALES");
        text.setSpan(new com.example.mitsubishicar.utility.TypefaceSpan(Cars.this, "BebasNeue Bold.ttf"), 0, text.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        text.setSpan(new ForegroundColorSpan(Color.parseColor("#666666")), 0, text.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);*/

        toolbar_title.setText(toolbar_text);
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
		
		pd = new ProgressDialog(this);
		pd.setMessage("Loading");
        //pd.setCancelable(true);


       /* bar = getActionBar();
        bar.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#1F262E")));
       // bar.setTitle("Mitsubishi Car");
        Spannable text = new SpannableString("MITSUBISHI CAR");
        text.setSpan(new com.example.mitsubishicar.utility.TypefaceSpan(FaceTwit.this, "BebasNeue.otf"), 0, text.length(),
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        text.setSpan(new ForegroundColorSpan(Color.WHITE), 0, text.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
        bar.setTitle(text);
        bar.setIcon(getResources().getDrawable(
                R.drawable.top_bar_logo));*/
		
		wv = (WebView)findViewById(R.id.webView1);
		
		
		
		Bundle extras = getIntent().getExtras();
		if (extras != null){
		String web = extras.getString("web");
		String twit = extras.getString("twitter");
		String face = extras.getString("face");
        String link = extras.getString("link");
		if (web != null)
		    loadWebsite(web);
		else if (twit != null)
			loadWebsite(twit);
		else if (face != null)
			loadWebsite(face);
        else if (link != null)
            loadWebsite(link);
		}
			
		
		
		
		
		
	}
	
	public void loadWebsite( String url) {
        final AlertDialog alertDialog = new AlertDialog.Builder(this).create();
	
	  progressBar = ProgressDialog.show(FaceTwit.this, null, "Loading,Please Wait...");
        progressBar.setCancelable(true);



     wv.setWebViewClient(new WebViewClient() {
         public boolean shouldOverrideUrlLoading(WebView view, String url) {
             
             view.loadUrl(url);
             return true;
         }

         public void onPageFinished(WebView view, String url) {
            
             if (progressBar.isShowing()) {
                 progressBar.dismiss();
             }
         }

         @SuppressWarnings("deprecation")
		public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
             

             alertDialog.setTitle("INTERNET CONNECTIVITY");
             alertDialog.setMessage("Sorry! No Internet");
             alertDialog.setButton("OK", new DialogInterface.OnClickListener() {
                 public void onClick(DialogInterface dialog, int which) {
                     return;
                 }
             });

             runOnUiThread(new Runnable() {
                 @Override
                 public void run() {
                     alertDialog.show();
                 }
             });

         }
     });


     wv.loadUrl(url);
 }

    @Override
    public void onBackPressed() {
        super.onBackPressed();


        /*Intent i = new Intent(FaceTwit.this,Home.class);
        startActivity(i);
        finish();*/

    }
}
		
		
	
		
	
	
	
