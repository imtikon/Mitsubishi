package com.mobioapp.mitsubishi;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;




import android.annotation.SuppressLint;
import android.app.ActionBar;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ListView;

import com.mobioapp.mitsubishi.JsonData.DataClass;
import com.mobioapp.mitsubishi.utility.Subcat_Adapter;

public class Caller extends Fragment {

    ListView lv;

    String subcat_name = " ";
    String subcat_photo = " ";

    ProgressDialog Progress;

    public static JSONArray notifications2 = null;
    Subcat_Adapter subAd;
    JSONObject jsonObject_1;
    ActionBar bar;


    public static ArrayList<DataClass> jsonList = null;


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:

                return true;
            default:
                return super.onOptionsItemSelected(item);
        }

    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View rootView = inflater.inflate(R.layout.cartwolist, container, false);
        return rootView;

    }


    @SuppressLint("NewApi")
    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        // TODO Auto-generated method stub
        super.onViewCreated(view, savedInstanceState);

        bar = getActivity().getActionBar();

        Progress = new ProgressDialog(getActivity());

        jsonList = new ArrayList<DataClass>();

        NotificationTask nt = new NotificationTask();
        nt.execute();

        lv = (ListView) view.findViewById(R.id.listView1);
        lv.setOnItemClickListener(new OnItemClickListener() {

            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int arg2,
                                    long arg3) {


                    Intent intent = null;

                    intent = new Intent(getActivity(), MitsuBishiApp.class);
                    intent.putExtra("Sedan","Sedan");
                    intent.putExtra("Title",jsonList.get(arg2).getSubcat_name());
                    intent.putExtra("sedanpos",arg2);

                    startActivity(intent);


            }
        });
    }


    public class NotificationTask extends AsyncTask<Void, String, String> {


        @Override
        protected void onPreExecute() { // TODO Auto-generated method stub
            super.onPreExecute();
        }


        @Override
        protected String doInBackground(Void... params) {


            jsonObject_1 = Cars.jObject_0;

            System.out.println("jsonObject_1"+jsonObject_1.toString());

            try {

                notifications2 = jsonObject_1.getJSONArray("sub_cat");

                JSONObject jObject_1 = null;

                for (int j = 0; j < notifications2.length(); j++) {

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

                subAd = new Subcat_Adapter(
                        getActivity(), jsonList);

                lv.setAdapter(subAd);


        }


    }


}
	
	


