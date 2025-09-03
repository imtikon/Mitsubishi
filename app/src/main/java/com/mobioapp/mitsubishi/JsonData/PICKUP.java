package com.mobioapp.mitsubishi.JsonData;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import com.mobioapp.mitsubishi.Cars;
import com.mobioapp.mitsubishi.MitsuBishiApp;
import com.mobioapp.mitsubishi.R;
import com.mobioapp.mitsubishi.utility.ConnectionDetector;
import com.mobioapp.mitsubishi.utility.Subcat_Adapter;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

/**
 * Created by Rohan on 4/21/2015.
 */
public class PICKUP extends Fragment {


    ListView lv;

    String subcat_name = " ";
    String subcat_photo = " ";

    ConnectionDetector cd;
    ProgressDialog Progress;
    public static JSONArray notifications2 = null;
    Subcat_Adapter subAd;

    public static ArrayList<DataClass> jsonList = null;



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View rootView = inflater.inflate(R.layout.cartwolist,container, false);
        jsonList = new ArrayList<DataClass>();
        return rootView;

    }


    @SuppressLint("NewApi")
    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        // TODO Auto-generated method stub
        super.onViewCreated(view, savedInstanceState);
        /*ActionBar actionBar = getActivity().getActionBar();
        actionBar.setHomeButtonEnabled(true);*/


        cd = new ConnectionDetector(getActivity());

        Progress = new ProgressDialog(getActivity());

        NotificationTask nt = new NotificationTask();
        nt.execute();


        lv = (ListView) view.findViewById(R.id.listView1);
        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {

            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int arg2,
                                    long arg3) {

                Intent intent = null;


                intent = new Intent(getActivity(),MitsuBishiApp.class);
                intent.putExtra("Sedan","PICKUP");
                intent.putExtra("Title",jsonList.get(arg2).getSubcat_name());
                intent.putExtra("pickuppos",arg2);
                startActivity(intent);






            }
        });
    }


    public class NotificationTask extends AsyncTask<Void, String, String> {


        @Override
        protected void onPreExecute() { // TODO Auto-generated method stub
            super.onPreExecute();
        }


        @SuppressWarnings("null")
        @Override
        protected String doInBackground(Void... params) {


            try {


                JSONObject jsonObject_1;

                jsonObject_1 = Cars.pickup_obj;

                notifications2 = jsonObject_1.getJSONArray("sub_cat");

                JSONObject jObject_1 = null;

                for (int j = 0 ; j < notifications2.length(); j++){

                    jObject_1 = notifications2.getJSONObject(j);

                    subcat_name = jObject_1.getString("name");
                    subcat_photo = jObject_1.getString("photo");
                    DataClass dataCl = new DataClass();
                    dataCl.setSubcat_name(subcat_name);
                    dataCl.setSubcat_photo(subcat_photo);
                    jsonList.add(dataCl);



                }




            } catch (JSONException e) {
                e.printStackTrace();
            }


            return null;
        }


        protected void onPostExecute(String result) {
            // TODO Auto-generated method stub
            super.onPostExecute(result);

            try {

                if (jsonList != null) {
                    if (jsonList.size() > 0) {

                        subAd = new Subcat_Adapter(
                                getActivity(), jsonList);

                        lv.setAdapter(subAd);

                    }
                }

                else {
                    Toast toast = Toast.makeText(getActivity(),
                            "Nothing New!", Toast.LENGTH_SHORT);
                    toast.setGravity(Gravity.CENTER, 0, 0);
                    toast.show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        }


    }



}
