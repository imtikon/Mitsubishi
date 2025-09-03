package com.mobioapp.mitsubishi.utility;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * Created by Rohan on 4/29/2015.
 */
public class JsonDb extends SQLiteOpenHelper {



    public static final String TABLE_CONNTACTS = "jsonurl";
    public static final String COLUMN_ID = "jid";
    public static final String COLUMN_URL = "jurl";


    private static final String DATABASE_NAME = "jsonurls.db";
    private static final int DATABASE_VERSION = 1;



    private static final String DATABSE_CREATE = "create table "+
            TABLE_CONNTACTS+ "(" +COLUMN_ID+
            " integer primary key autoincrement, "
            +COLUMN_URL + " text );";

    public JsonDb(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {

        sqLiteDatabase.execSQL(DATABSE_CREATE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i2) {

        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_CONNTACTS);
        onCreate(sqLiteDatabase);

    }
}
