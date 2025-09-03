package com.mobioapp.mitsubishi.utility;



import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class MyContactDb extends SQLiteOpenHelper{
	
	
	public static final String TABLE_CONNTACTS = "annoucement";
	public static final String COLUMN_ID = "cid";
	public static final String COLUMN_CID = "id";
	public static final String COLUMN_TITLE = "title";
	public static final String COLUMN_DESCRIPTION = "details";
	public static final String COLUMN_STATUS = "status";
	public static final String COLUMN_CREATED = "created_at";
	public static final String COLUMN_UPDATED = "updated_at" ;
	public static final String COLUMN_HUMAN_DATE = "human_date";
	public static final String COLUMN_THUMBS = "thumbs";
	public static final String COLUMN_MEDIUM = "medium";
	public static final String COLUMN_full = "full";
	
	private static final String DATABASE_NAME = "announcements.db";
	private static final int DATABASE_VERSION = 1;
	
	
	//database cretion sql statement
		private static final String DATABSE_CREATE = "create table "+
		                                            TABLE_CONNTACTS+ "(" +COLUMN_ID+
		                                             " integer primary key autoincrement, "
		                                             +COLUMN_CID + " text, "+COLUMN_TITLE+ 
		                                             " text, "+COLUMN_DESCRIPTION+ " text, "+COLUMN_STATUS+
		                                             " text, "+COLUMN_CREATED+ " text,"+COLUMN_HUMAN_DATE+ " text,"
		                                             +COLUMN_THUMBS+ " text,"+COLUMN_MEDIUM+ " text,"+COLUMN_full+ " text,"
		                                             		+ " "+COLUMN_UPDATED+ " text );";

	public MyContactDb(Context context, String name, CursorFactory factory, int version) {
		super(context, DATABASE_NAME, null, DATABASE_VERSION);
		
	}

	@Override
	public void onCreate(SQLiteDatabase db) {
		db.execSQL(DATABSE_CREATE);
		
	}

	@Override
	public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
		Log.w(MyContactDb.class.getName(), "Upgrading database from version " + oldVersion + " to "
	            + newVersion + ", which will destroy all old data");
		db.execSQL("DROP TABLE IF EXISTS " + TABLE_CONNTACTS);
		onCreate(db);
		
	}

}
