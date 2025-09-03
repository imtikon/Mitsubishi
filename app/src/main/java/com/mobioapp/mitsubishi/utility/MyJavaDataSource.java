package com.mobioapp.mitsubishi.utility;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;

/**
 * Created by Rohan on 4/29/2015.
 */
public class MyJavaDataSource {

    private SQLiteDatabase database;
    private JsonDb myDbHelper;
    private String[] allColumns ={JsonDb.COLUMN_ID,JsonDb.COLUMN_URL

    };


    public MyJavaDataSource(Context context){
        myDbHelper = new JsonDb(context, null, null, 0);
    }


    public void open() throws SQLException {
        database = myDbHelper.getWritableDatabase();
    }

    public synchronized void close(){
        myDbHelper.close();
    }


    public long Insert(String url){

        ContentValues values = new ContentValues();
        values.put(JsonDb.COLUMN_URL,url);
        System.out.println("Database"+ url);
        return this.database.insert(JsonDb.TABLE_CONNTACTS, null, values);

    }


    public ArrayList<Url> fetchAlldata() {

        Cursor data = this.database.query(
                JsonDb.TABLE_CONNTACTS, null, null, null, null,
                null, null);

        ArrayList<Url> userList=new ArrayList<Url>();
        //ArrayList userList=new ArrayList();
        System.out.println("data = "+data.getCount());
        if(data !=null && data.getCount()>0){

            data.moveToFirst();
            do
            {
                String i = data.getString(data.getColumnIndex(JsonDb.COLUMN_URL));
                Url url=new Url(i);
                userList.add(url);
            }while(data.moveToNext());

        }
        return userList;


    }
}
