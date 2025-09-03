package com.mobioapp.mitsubishi.utility;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.mobioapp.mitsubishi.R;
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
public class GeneralQuery extends Fragment implements View.OnClickListener{


    Button submit;
    EditText name_first,name_last, address, email,phone,query;
    String user_firstname, user_lastname, user_address, user_email,user_query,user_phone;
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
    ConnectionDetector cd;
    Typeface tf;

    @Override
    public View onCreateView(LayoutInflater inflater,  ViewGroup container,  Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.general_query, container, false);

        cd = new ConnectionDetector(getActivity());


        name_first = (EditText) view.findViewById(R.id.queryname);
        name_last = (EditText) view.findViewById(R.id.queryname_last);
        address = (EditText) view.findViewById(R.id.query_address);
        email = (EditText) view.findViewById(R.id.queryemail);
        phone = (EditText) view.findViewById(R.id.queryphoneNumber);
        query = (EditText) view.findViewById(R.id.query_query);

        submit = (Button) view.findViewById(R.id.querybuttonsend);


        tf = Typeface.createFromAsset(getActivity().getAssets(), "font/BebasNeue Bold.ttf");
        name_first.setTypeface(tf);
        name_last.setTypeface(tf);
        address.setTypeface(tf);
        email.setTypeface(tf);
        phone.setTypeface(tf);
        query.setTypeface(tf);

        submit.setOnClickListener(this);


        return view;
    }

    public void getFormData() {


        user_firstname = name_first.getText().toString();
        user_lastname = name_last.getText().toString();
        user_address = address.getText().toString();
        user_email = email.getText().toString();
        user_query = phone.getText().toString();
        user_phone = query.getText().toString();

      /*  if (user_name.length() > 0 && user_msgBody.length() > 0) {*/

        if(cd.isConnectingToInternet()) {
            if (isDataValid() && checkValidation()) {

                doRegister();
            } else {
            }
        }else{


            Toast toast = Toast.makeText(getActivity(),
                    "No Internet", Toast.LENGTH_LONG);
            toast.setGravity(Gravity.CENTER, 0, 0);
            toast.show();

        }
    }

    @Override
    public void onClick(View v) {
        // TODO Auto-generated method stub
        switch (v.getId()) {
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

        params.put("first_name", user_firstname);
        params.put("last_name", user_lastname);
        params.put("address", user_address);
        params.put("email", user_email);
        params.put("phone_no", user_query);
        params.put("query", user_phone);


        client.post(getActivity(), URLs.QUERY, params,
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
                        mProgress = new ProgressDialog(getActivity());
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
                                        getActivity(),
                                        "Registration Successfull!",
                                        Toast.LENGTH_SHORT);
                                toast.setGravity(Gravity.CENTER, 0, 0);
                                toast.show();

                                name_first.setText("");
                                name_last.setText("");
                                address.setText("");
                                email.setText("");
                                phone.setText("");
                                query.setText("");

                                Intent intent = new Intent(
                                        getActivity(),
                                        GeneralQuery.class);
                                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                                        | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                startActivity(intent);



                            }

                            else {

                                Toast toast = Toast.makeText(getActivity(),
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
                        Toast toast = Toast.makeText(getActivity(), "Registration Failure!",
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

    private boolean checkValidation() {
        boolean ret = true;


        if (!Validation.isEmailAddress(email, true)) ret = false;
        /*if (!Validation.isPhoneNumber(phone, true)) ret = false;*/

        return ret;
    }



    private boolean isDataValid(){

        if(name_first.getText().toString().length() == 0){


            Toast.makeText(getActivity(), "Insert First Name", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if (name_last.getText().toString().length() == 0){


            Toast.makeText(getActivity(), "Insert Last Name", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if(email.getText().toString().length() == 0) {


            Toast.makeText(getActivity(), "Insert Email", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if(phone.getText().toString().length() == 0){


            Toast.makeText(getActivity(), "Insert Phone", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if(address.getText().toString().length() == 0) {


            Toast.makeText(getActivity(), "Insert Address", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if(query.getText().toString().length() == 0){


            Toast.makeText(getActivity(), "Insert Query", Toast.LENGTH_SHORT).show();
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
