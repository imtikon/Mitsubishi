package com.mobioapp.mitsubishi;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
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
public class FeedBack extends Fragment implements View.OnClickListener{


    Button submit;
    EditText name,email, phone, vehicle , registration , chassis,odometer, date,comments;
    Spinner spin_location;
    String user_name, user_email, user_phone, user_vehicle , user_registration, user_chassis, user_odometer,user_date,user_comments;
    String spin_location_text,spin_text;
    ArrayAdapter array_adapter_spinner;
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

    private static final String[] COUNTRIES = new String[] { "Preferred Servicing Location",
            "Dhaka", "Chittagong" };

    @Override
    public View onCreateView(LayoutInflater inflater,  ViewGroup container,  Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.feedback, container, false);

        cd = new ConnectionDetector(getActivity());

        name = (EditText) view.findViewById(R.id.queryname);

        email = (EditText) view.findViewById(R.id.query_email);
        phone = (EditText) view.findViewById(R.id.query_phone);
        vehicle = (EditText) view.findViewById(R.id.query_model);
        registration = (EditText) view.findViewById(R.id.query_registration_number);
        chassis = (EditText) view.findViewById(R.id.query_chesis_number);
        odometer = (EditText) view.findViewById(R.id.query_odometer_running);
        date = (EditText) view.findViewById(R.id.query_date);
        comments = (EditText) view.findViewById(R.id.query_comments);
        spin_location = (Spinner) view.findViewById(R.id.spinner_location);
        MyArrayAdapter array = new MyArrayAdapter(getActivity());
        array_adapter_spinner = new ArrayAdapter(getActivity(), android.R.layout.simple_dropdown_item_1line, getResources().getStringArray(R.array.location));
        spin_location.setAdapter(array);



        submit = (Button) view.findViewById(R.id.querybuttonsend);


        tf = Typeface.createFromAsset(getActivity().getAssets(), "font/BebasNeue Bold.ttf");
        name.setTypeface(tf);
        email.setTypeface(tf);
        phone.setTypeface(tf);
        vehicle.setTypeface(tf);
        registration.setTypeface(tf);
        chassis.setTypeface(tf);
        odometer.setTypeface(tf);
        date.setTypeface(tf);
        comments.setTypeface(tf);




        submit.setOnClickListener(this);


        return view;
    }


    private class MyArrayAdapter extends BaseAdapter {

        private LayoutInflater mInflater;;

        public MyArrayAdapter(Context context) {
            // TODO Auto-generated constructor stub
            mInflater = LayoutInflater.from(context);
        }

        @Override
        public int getCount() {
            // TODO Auto-generated method stub
            return COUNTRIES.length;
        }

        @Override
        public Object getItem(int position) {
            // TODO Auto-generated method stub
            return position;
        }

        @Override
        public long getItemId(int position) {
            // TODO Auto-generated method stub
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            // TODO Auto-generated method stub
            final ListContent holder;
            View v = convertView;
            if (v == null) {
                v = mInflater.inflate(R.layout.my_spinner_style, null);
                holder = new ListContent();

                holder.name = (TextView) v.findViewById(R.id.textView1);

                v.setTag(holder);
            } else {

                holder = (ListContent) v.getTag();
            }

            holder.name.setTypeface(tf);
            holder.name.setText("" + COUNTRIES[position]);

            return v;
        }

    }

    static class ListContent {

        TextView name;

    }


    public void getFormData() {


        user_name = name.getText().toString();
        user_email = email.getText().toString();
        user_phone = phone.getText().toString();
        user_vehicle = vehicle.getText().toString();
        user_registration = registration.getText().toString();
        user_chassis = chassis.getText().toString();
        user_odometer = odometer.getText().toString();
        user_date = date.getText().toString();
        user_comments = comments.getText().toString();
        spin_location_text = (String) spin_location.getSelectedItem().toString();

        Log.e("Spinner item 1 ",""+spin_location_text);

        spin_location.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {

                spin_text = array_adapter_spinner.getItem(i).toString();



                //spin_location_text = array_adapter_spinner.getItem(i).toString();

               // Log.e("Spinner item 2 ",""+spin_location_text);

            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });






        //if (user_name.length() > 0 && user_msgBody.length() > 0) {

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


        params.put("req_name", user_name);
        params.put("phone_no", user_phone);
        params.put("email", user_email);
        params.put("vehicle_model", user_vehicle);
        params.put("registration_no", user_registration);
        params.put("chassis_no", user_chassis);
        params.put("odometer_running", user_odometer);
        params.put("comments", user_comments);
        params.put("preferred_date", user_date);
        params.put("preferred_servicing_location", spin_location_text);

        client.post(getActivity(), URLs.SERVICE_APPOINTMENT, params,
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

                                /*JSONObject user = jsonResult
                                        .getJSONObject("data");
                                System.out.println("Success JSON: "
                                        + user.toString());*/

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


                                name.setText("");
                                email.setText("");
                                vehicle.setText("");
                                registration.setText("");
                                phone.setText("");
                                chassis.setText("");
                                odometer.setText("");
                                date.setText("");
                                comments.setText("");

                                Intent intent = new Intent(
                                        getActivity(),
                                        FeedBack.class);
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

        if(name.getText().toString().length() == 0){


            Toast.makeText(getActivity(), "Insert Name", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if (email.getText().toString().length() == 0){


            Toast.makeText(getActivity(), "Insert Email", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if (phone.getText().toString().length() == 0){


            Toast.makeText(getActivity(), "Insert Phone Number", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if(vehicle.getText().toString().length() == 0) {


            Toast.makeText(getActivity(), "Insert Vehicle Model", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if(registration.getText().toString().length() == 0){


            Toast.makeText(getActivity(), "Insert Registration Number", Toast.LENGTH_SHORT).show();
            return false;


        }


        else if(chassis.getText().toString().length() == 0){


            Toast.makeText(getActivity(), "Insert Chassis Number", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if(odometer.getText().toString().length() == 0){


            Toast.makeText(getActivity(), "Insert Odometer Running", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if(date.getText().toString().length() == 0){


            Toast.makeText(getActivity(), "Insert Date", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if(comments.getText().toString().length() == 0){


            Toast.makeText(getActivity(), "Insert Comments", Toast.LENGTH_SHORT).show();
            return false;


        }

        else if("Preferred Servicing Location".equals(spin_location_text)){


            Toast.makeText(getActivity(), "Choose Servicing Location", Toast.LENGTH_SHORT).show();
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
