package com.mobioapp.mitsubishi.utility;

import android.os.AsyncTask;
import android.util.Log;
import android.widget.ListView;

import com.mobioapp.mitsubishi.WhatsNewActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Created by nasif on 1/6/16.
 */
public class SwipeJson extends AsyncTask<Void, String, String> {




    ListView lv;
    HashMap<String, String> map;
    ArrayList<HashMap<String, String>> mylist = new ArrayList<HashMap<String, String>>();

    String title = " ";
    String updated_at = " ";
    String details = " ";
    String id = " ";
    String status = " ";
    String created_at = " ";
    String human_date = " ";
    String thumbs = " ";
    String full = " ";
    String medium = " ";

    JSONArray notifications = null;
    JSONParser jParser;
    JSONObject json;

    @Override
    protected String doInBackground(Void... params) {
        jParser = new JSONParser();
        json = jParser.getJSONFromUrl(URLs.ALL_ANNOUNCEMENT_CURRENT_OFFERS);


            Log.e("JSON_OF_Whats_New", "" + json);
            System.out.println("JSON:::" + json.toString());


            try {
                // Getting Array of Contacts
                notifications = json.getJSONArray("messages");
                System.out.println("JSON:::" + notifications.toString());
                // looping through All Contacts
                if (notifications.length() == 0) {



                }
                for (int i = 0; i < notifications.length(); i++) {
                    JSONObject c = notifications.getJSONObject(i);

                    // Storing each json item in variable
                    id = c.getString("id");
                    title = c.getString("title");
                    details = c.getString("details");
                    created_at = c.getString("created_at");
                    updated_at = c.getString("updated_at");
                    human_date = c.getString("human_date");
                    thumbs = c.getString("thumbs");
                    medium = c.getString("medium");
                    full = c.getString("full");
                    // saveTodatabase();

                    Log.e("title", title);

                    map = new HashMap<String, String>();
                    map.put("id", id);
                    map.put("title", title);
                    map.put("details", details);
                    map.put("created_at", created_at);
                    map.put("updated_at", updated_at);
                    map.put("human_date", human_date);
                    map.put("thumbs", thumbs);
                    map.put("medium", medium);
                    map.put("full", full);
                    Log.e("map", map.toString());
                    mylist.add(map);
                    Log.e("List", mylist.toString());

                    // savePreference(title, time);
                }


            } catch (JSONException e) {
                e.printStackTrace();
            }




        return null;
    }


    @Override
    protected void onPostExecute(String s) {
        super.onPostExecute(s);


        WhatsNewActivity.swipeList = mylist;

        Log.e("SwipeList",""+WhatsNewActivity.swipeList);
        Log.e("SwipeList Mylist",""+ mylist);



    }
}
