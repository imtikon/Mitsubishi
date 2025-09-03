package com.mobioapp.mitsubishi;

import android.app.ActionBar;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.Toolbar;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.mobioapp.mitsubishi.utility.ConnectionDetector;
import com.mobioapp.mitsubishi.utility.URLs;
import com.mobioapp.mitsubishi.utility.Validation;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.apache.http.Header;
import org.apache.http.NameValuePair;
import org.json.JSONObject;

import java.util.List;

/**
 * Created by Rohan on 5/4/2015.
 */
public class FeedBackAct extends FragmentActivity implements View.OnClickListener {


    Button submit;
    EditText name_first,name_last, address, email, phone, suggestion;
    String user_namefirst, user_namelast, user_address, user_email, user_phone, user_suggestion;
    String result;
    String jsonresult;
    String jsonstring;
    String json;
    String send_jsonstring;
    ProgressDialog mProgress;
    String user;
    List<NameValuePair> nameValuePairs;
    boolean server;
    SharedPreferences pref;
    ActionBar bar;
    ConnectionDetector cd;
    Toolbar tBar;
    TextView toolbar_title;
    ImageView toolbar_icon;
    Typeface tf;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.feedbackact);

        cd = new ConnectionDetector(FeedBackAct.this);

        tf = Typeface.createFromAsset(getAssets(), "font/BebasNeue Bold.ttf");

        tBar = (Toolbar)findViewById(R.id.action_toolbar);
        toolbar_title = (TextView) tBar.findViewById(R.id.toolbar_title);

        toolbar_title.setText("FEEDBACK");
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

        name_first = (EditText) findViewById(R.id.feedback_name);
        name_last = (EditText) findViewById(R.id.feedback_namelast);
        address = (EditText) findViewById(R.id.feedback_address);
        email = (EditText) findViewById(R.id.feedback_email);
        phone = (EditText) findViewById(R.id.feedback_phoneNumber);
        suggestion = (EditText) findViewById(R.id.feedback_suggesstion);
        submit = (Button) findViewById(R.id.querybuttonsend);


        name_first.setTypeface(tf);
        name_last.setTypeface(tf);
        address.setTypeface(tf);
        email.setTypeface(tf);
        phone.setTypeface(tf);
        suggestion.setTypeface(tf);


        submit.setOnClickListener(this);



    }


    public void getFormData() {

        user_namefirst = name_first.getText().toString();
        user_namelast = name_last.getText().toString();
        user_address = address.getText().toString();
        user_email = email.getText().toString();
        user_phone = phone.getText().toString();
        user_suggestion = suggestion.getText().toString();

       /* if (user_name.length() > 0 && user_msgBody.length() > 0) {*/

        if(cd.isConnectingToInternet()) {

            if (isDataValid() && checkValidation()) {
                doRegister();
            } else {
            }

        }else{

            Toast toast = Toast.makeText(FeedBackAct.this,
                    "No Internet", Toast.LENGTH_LONG);
            toast.setGravity(Gravity.CENTER, 0, 0);
            toast.show();


        }
    }

    @Override
    public void onClick(View view) {

        switch (view.getId()) {
            case R.id.querybuttonsend:
                getFormData();
                break;

            default:
                break;
        }

    }

    private void doRegister() {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("first_name", user_namefirst);
        params.put("last_name", user_namelast);
        params.put("address", user_address);
        params.put("email", user_email);
        params.put("phone_no", user_phone);
        params.put("feedback", user_suggestion);
        client.post(FeedBackAct.this, URLs.FEEDBACK, params,
                new AsyncHttpResponseHandler() {

                    @Override
                    public void onFinish() {
                        // TODO Auto-generated method stub
                        super.onFinish();
                        mProgress.dismiss();
                    }

                    @Override
                    public void onStart() {
                        // called before request is started
                        mProgress = new ProgressDialog(FeedBackAct.this);
                        mProgress.setMessage("Registering...");
                        mProgress.show();
                    }

                    @Override
                    public void onSuccess(int statusCode, Header[] headers,
                                          byte[] response) {




                        //   Toast.makeText(getActivity(), "Success!", Toast.LENGTH_SHORT).show();
                        // called when response HTTP status is "200 OK"
                        try {
                            JSONObject jsonResult = new JSONObject(new String(
                                    response));

                            System.out.println("Return JSON Object: "
                                    + jsonResult.toString());

                            String msg = jsonResult.getString("message");

                            if (msg.equals("success")) {

                            /*    User.Id = user.getString("id");
                                User.Name = user.getString("name");
                                User.Address = user.getString("address");
                                User.Email = user.getString("email");
                                User.Phone = user.getString("phone_no");

                                SharedPreferences.Editor editor = pref.edit();
                                editor.putString("user_id",
                                        user.getString("id"));
                                // Storing
                                editor.putBoolean("log_track", true); // string
                                editor.commit(); // commit changes*/

                                Toast toast = Toast.makeText(
                                        FeedBackAct.this,
                                        "Registration Successfull!",
                                        Toast.LENGTH_SHORT);
                                toast.setGravity(Gravity.CENTER, 0, 0);
                                toast.show();

                                name_first.setText("");
                                name_last.setText("");
                                address.setText("");
                                phone.setText("");
                                email.setText("");
                                suggestion.setText("");

                                Intent intent = new Intent(
                                        FeedBackAct.this,
                                        FeedBack.class);
                                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                                        | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                startActivity(intent);



                            }

                            else {

                                Toast toast = Toast.makeText(FeedBackAct.this,
                                        "Registration Failure!",
                                        Toast.LENGTH_SHORT);
                                toast.setGravity(Gravity.CENTER, 0, 0);
                                toast.show();

                            }

                        } catch (Exception e) {

                            //Toast toast = Toast.makeText(getActivity(), "Error!",
                            //  Toast.LENGTH_SHORT);
                            //toast.setGravity(Gravity.CENTER, 0, 0);
                            //toast.show();
                            System.out.println("JSON Parse Error: " + result);
                        }

                    }

                    @Override
                    public void onFailure(int statusCode, Header[] headers,
                                          byte[] errorResponse, Throwable e) {
                        // called when response HTTP status is "4XX" (eg. 401,
                        // 403, 404)
                        Toast toast = Toast.makeText(FeedBackAct.this, "Registration Failure!",
                                Toast.LENGTH_SHORT);
                        toast.setGravity(Gravity.CENTER, 0, 0);
                        toast.show();
                    }

                    @Override
                    public void onRetry(int retryNo) {
                        // called when request is retried
                    }
                });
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


    private boolean checkValidation() {
        boolean ret = true;


        if (!Validation.isEmailAddress(email, true)) ret = false;
        /*if (!Validation.isPhoneNumber(phone, true)) ret = false;*/

        return ret;
    }



    private boolean isDataValid(){

        if(name_first.getText().toString().length() == 0){


            Toast.makeText(FeedBackAct.this, "Insert First Name", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if (name_last.getText().toString().length() == 0){


            Toast.makeText(FeedBackAct.this, "Insert Last Name", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if(email.getText().toString().length() == 0) {


            Toast.makeText(FeedBackAct.this, "Insert Email", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if(phone.getText().toString().length() == 0){


            Toast.makeText(FeedBackAct.this, "Insert Phone Number", Toast.LENGTH_SHORT).show();
            return false;


        }


        else if(address.getText().toString().length() == 0) {


            Toast.makeText(FeedBackAct.this, "Insert Address", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if(suggestion.getText().toString().length() == 0){


            Toast.makeText(FeedBackAct.this, "Insert Suggestion", Toast.LENGTH_SHORT).show();
            return false;


        }

        /*else if(email.getText().toString().equals("")){

            txtemail.setTextColor(Color.RED);
            txtemail.setBackgroundColor(Color.WHITE);

            Toast.makeText(getActivity(), "Insert email", Toast.LENGTH_SHORT).show();
            return false;


        }*/



        return true;
    }
}
