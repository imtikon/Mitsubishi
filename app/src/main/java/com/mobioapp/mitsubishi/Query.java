package com.mobioapp.mitsubishi;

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

import com.mobioapp.mitsubishi.utility.ConnectionDetector;
import com.mobioapp.mitsubishi.utility.Validation;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.mobioapp.mitsubishi.utility.URLs;

import org.apache.http.Header;
import org.json.JSONObject;

public class Query extends Fragment implements View.OnClickListener{
	
	
	Button submit;
    EditText first_name,last_name,address,email,phonenumber,product;
    String user_name,user_name_last,user_address,user_email,user_phonenumber,user_product;

    String result;
    ProgressDialog mProgress;
    boolean server;
    SharedPreferences pref;
    ConnectionDetector cd;
    Typeface tf;
	
    @Override
    public View onCreateView(LayoutInflater inflater,  ViewGroup container,  Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.queryy, container, false);

        cd = new ConnectionDetector(getActivity());
        first_name = (EditText) view.findViewById(R.id.queryname);
        last_name = (EditText) view.findViewById(R.id.queryname_last);
        address = (EditText) view.findViewById(R.id.query_address);
        email = (EditText) view.findViewById(R.id.queryemail);
        phonenumber = (EditText) view.findViewById(R.id.queryphoneNumber);
        product = (EditText) view.findViewById(R.id.query_product);
        submit = (Button) view.findViewById(R.id.querybuttonsend);

        tf = Typeface.createFromAsset(getActivity().getAssets(), "font/BebasNeue Bold.ttf");
        first_name.setTypeface(tf);
        last_name.setTypeface(tf);
        address.setTypeface(tf);
        email.setTypeface(tf);
        phonenumber.setTypeface(tf);
        product.setTypeface(tf);



        submit.setOnClickListener(this);

        return view;
    }

    public void getFormData() {

        user_name = first_name.getText().toString();
        user_name_last = last_name.getText().toString();
        user_address = address.getText().toString();
        user_email = email.getText().toString();
        user_phonenumber = phonenumber.getText().toString();
        user_product = product.getText().toString();

        if(cd.isConnectingToInternet()) {
            if (isDataValid() && checkValidation()) {
                doRegister();
            } else {
            }
        }else {

            Toast toast = Toast.makeText(getActivity(),
                    "No Internet", Toast.LENGTH_LONG);
            toast.setGravity(Gravity.BOTTOM, 0, 0);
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
        params.put("first_name", user_name);
        params.put("last_name", user_name_last);
        params.put("address", user_address);
        params.put("email", user_email);
        params.put("phone_no", user_phonenumber);
        params.put("product", user_product);

        client.post(getActivity(), URLs.QUOTATIONS, params,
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


                                first_name.setText("");
                                last_name.setText("");
                                address.setText("");
                                email.setText("");
                                phonenumber.setText("");
                                product.setText("");

                                Intent intent = new Intent(
                                        getActivity(),
                                        Query.class);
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
        return ret;
    }



    private boolean isDataValid(){



        if(first_name.getText().toString().length() == 0){

            Toast.makeText(getActivity(), "Insert First Name", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if(last_name.getText().toString().length() == 0){

            Toast.makeText(getActivity(), "Insert Last Name", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if (email.getText().toString().length() == 0){

            Toast.makeText(getActivity(), "Insert Email", Toast.LENGTH_SHORT).show();
            return false;


        }


        else if (address.getText().toString().length() == 0){

            Toast.makeText(getActivity(), "Insert Address", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if(phonenumber.getText().toString().length() == 0) {

            Toast.makeText(getActivity(), "Insert Phone Number", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if(product.getText().toString().length() == 0){

            Toast.makeText(getActivity(), "Insert Product", Toast.LENGTH_SHORT).show();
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
