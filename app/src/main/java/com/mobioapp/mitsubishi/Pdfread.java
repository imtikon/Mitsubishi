package com.mobioapp.mitsubishi;

import java.io.File;

import com.koushikdutta.async.future.FutureCallback;
import com.koushikdutta.ion.Ion;
import com.koushikdutta.ion.ProgressCallback;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.widget.TextView;

public class Pdfread extends Activity{

	
	
	TextView tv_loading;
    String dest_file_path = "pdf-testt.pdf";
    String des = Environment.getExternalStorageDirectory().getAbsolutePath()+"/pdf-testt.pdf";
    int downloadedSize = 0, totalsize;
    String download_file_url = "http://www.archive.org/download/Martyrs.pdf/Martyrs_text.pdf";
    float per = 0;
    File file2;
    
   String path2;
    
    
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        /*tv_loading = new TextView(this);
        setContentView(tv_loading);
        tv_loading.setGravity(Gravity.CENTER);
        tv_loading.setTypeface(null, Typeface.BOLD);*/
        //downloadAndOpenPDF();
        path2=Environment.getExternalStorageDirectory().getAbsolutePath()+"/pdf-testt.pdf";
        file2 = new File(path2);
        
        if(file2.exists()==true)
        {
        	
        	Uri path = Uri.fromFile(file2);
            Intent intent = new Intent();
            intent.setAction(android.content.Intent.ACTION_VIEW);
            intent.setDataAndType(path, "application/pdf");        
            startActivity(intent);
        	
        	
        }else
        {   
        	downloadFile(download_file_url,des);
        }
        
    }
    
    
    void OpenPDF(final File f) {
    	
    	
    	  
           try {
        	   Uri path = Uri.fromFile(f);
               Intent intent = new Intent();
               intent.setAction(android.content.Intent.ACTION_VIEW);
               intent.setDataAndType(path, "application/pdf");        
               startActivity(intent);
               finish();
           } catch (Exception e) {
               tv_loading
                       .setError("PDF Reader application is not installed in your device");
           }
        

    }
    
   
    
void downloadFile(String src, String dest) {

    	  final ProgressDialog progressDialog = new ProgressDialog(
    	    Pdfread.this);
    	  progressDialog.setTitle(getResources()
    	    .getString(R.string.alert_title11));
    	  progressDialog.setMessage(getResources().getString(R.string.alert_title11));
    	  // method stub
    	
    	  progressDialog.setIndeterminate(true);
    	  progressDialog.setCancelable(false);
    	  progressDialog.show();
    	  System.out.println(src);
    	  
    	  Ion.with(Pdfread.this)
    	    .load(src)
    	    .progressHandler(new ProgressCallback() {
    	     public void onProgress(long downloaded, long total) {
    	      System.out.println("" + downloaded + " / " + total);

    	      float d = Float.parseFloat(downloaded + "");
    	      float t = Float.parseFloat("" + total);
    	      float p = (d / t) * 100;
    	      System.out.println("" + p);
    	      // int p = Integer.parseInt(per+"");
    	      progressDialog.setMessage(getResources()
    	          .getString(R.string.alert_title11)
    	        );

    	     }
    	    }).write(new File(dest))
    	    .setCallback(new FutureCallback<File>() {

    	     @Override
    	     public void onCompleted(Exception e, File file) {
    	      // download done...
    	    	 progressDialog.dismiss();
    	    	 finish();
    	      // do stuff with the File or error
    	      
    	      if (file != null) {
    	    	  OpenPDF(file);
    	      }
    	      
    	      
    	     }
    	    });
    	  
    	   
    	 }
    
   

    void setTextError(final String message, final int color) {
        runOnUiThread(new Runnable() {
            public void run() {
                tv_loading.setTextColor(color);
                tv_loading.setText(message);
            }
        });

    }
    
    void setText(final String txt) {
        runOnUiThread(new Runnable() {
            public void run() {
                tv_loading.setText(txt);
            }
        });

    }


	@Override
	public void onBackPressed() {
		// TODO Auto-generated method stub
		super.onBackPressed();
		this.finish();
	}
    
    
    
    
    
}
