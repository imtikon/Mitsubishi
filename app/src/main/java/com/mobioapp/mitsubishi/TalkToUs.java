package com.mobioapp.mitsubishi;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.Button;

/**
 * Created by rohan on 1/27/16.
 */
public class TalkToUs extends Activity {

    Activity act;
    Dialog mDialog;

    @Override
    public void onCreate(Bundle savedInstanceState, PersistableBundle persistentState) {
        super.onCreate(savedInstanceState, persistentState);


        act = this;
        //selectAvailAbleLocation();

        mDialog = new Dialog(getApplicationContext());
        mDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        mDialog.getWindow().setBackgroundDrawable(
                new ColorDrawable(Color.parseColor("#f2f2f2")));

        mDialog.setContentView(R.layout.hotline_layout);
        mDialog.setCancelable(true);

        mDialog.show();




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
                Intent i = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:(+880)27271999"));
                startActivity(i);
                alert.dismiss();
            }
        });

        branchTow.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                Intent i = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:(+880)27271999"));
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


}
