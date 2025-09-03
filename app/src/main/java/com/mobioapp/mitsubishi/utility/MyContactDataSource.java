package com.mobioapp.mitsubishi.utility;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;





import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

public class MyContactDataSource {
	
	
	//database fields
	private SQLiteDatabase database;
	private MyContactDb myDbHelper;
	private String[] allColumns ={MyContactDb.COLUMN_ID,MyContactDb.COLUMN_CID,
			                     MyContactDb.COLUMN_TITLE,MyContactDb.COLUMN_DESCRIPTION,
			                     MyContactDb.COLUMN_STATUS,MyContactDb.COLUMN_CREATED,MyContactDb.COLUMN_HUMAN_DATE,
			                     MyContactDb.COLUMN_UPDATED,MyContactDb.COLUMN_THUMBS,MyContactDb.COLUMN_MEDIUM,MyContactDb.COLUMN_full
	};
	
	public MyContactDataSource(Context context){
		myDbHelper = new MyContactDb(context, null, null, 0);
	}
	
	public void open() throws SQLException{
		database = myDbHelper.getWritableDatabase();
	}
	
	public synchronized void close(){
		myDbHelper.close();
	}
	
	public void creareContacts(ArrayList<HashMap<String, String>> contacts) {
		if(contacts != null && contacts.size() > 0) {
			for (HashMap<String, String> contactMap : contacts) {
				ContentValues cv = new ContentValues();
				for (Map.Entry<String, String> entry : contactMap.entrySet()) {
					cv.put(entry.getKey(), entry.getValue());
				}
				database.insert(MyContactDb.TABLE_CONNTACTS, null, cv);
				
			}
		}
	}
	
	public void createContact() {
		// TODO
	}
	
	public Annoucement createContacts(Annoucement announcement){
		ContentValues cv = new ContentValues();
		cv.put(MyContactDb.COLUMN_CID, announcement.getContactId());
		cv.put(MyContactDb.COLUMN_TITLE, announcement.getTitle());
		cv.put(MyContactDb.COLUMN_DESCRIPTION, announcement.getDetails());
		cv.put(MyContactDb.COLUMN_STATUS, announcement.getStatus());
		cv.put(MyContactDb.COLUMN_CREATED, announcement.getCreated());
		cv.put(MyContactDb.COLUMN_UPDATED, announcement.getUpdated());
		cv.put(MyContactDb.COLUMN_HUMAN_DATE, announcement.getHuman_date());
		
		
		long insertId = database.insert(MyContactDb.TABLE_CONNTACTS, null, cv);
		
		Cursor cursor = database.query(MyContactDb.TABLE_CONNTACTS, allColumns, 
				MyContactDb.COLUMN_ID +"="+insertId, null, null, null, null);
		
		cursor.moveToFirst();
		Annoucement newContacts =  cursorToComment(cursor);
		cursor.close();
		
		return newContacts;
	}
	

	public void deleteContact(Annoucement announcement) {
		long id = announcement.getId();
		System.out.println("Comment deleted with id: " + id);
		database.delete(MyContactDb.TABLE_CONNTACTS, MyContactDb.COLUMN_ID + "=" +id, null);
	}
	
	
	
	
	public ArrayList<Annoucement> getAllofContacts() {
		ArrayList<Annoucement> contatcs = new ArrayList<Annoucement>();
		
		Cursor cursor = database.query(MyContactDb.TABLE_CONNTACTS, allColumns, null, null, null, null, null);
		cursor.moveToFirst();
		
		while (!cursor.isAfterLast()){
			Annoucement contatc = cursorToComment(cursor);
			contatcs.add(contatc);
			cursor.moveToNext();
		}
		
		cursor.close();
		
		return contatcs;
	}
	
	public ArrayList<HashMap<String, String>> getContatcs() {
		ArrayList<HashMap<String, String>> contatcs = new ArrayList<HashMap<String, String>>();
		
		Cursor cursor = database.query(MyContactDb.TABLE_CONNTACTS, allColumns, null, null, null, null, null);
		cursor.moveToFirst();
		while (!cursor.isAfterLast()) {
			HashMap<String, String> contact = new HashMap<String, String>();
			contact.put("title", cursor.getString(cursor.getColumnIndex("title")));
			contact.put("details", cursor.getString(cursor.getColumnIndex("details")));
			contact.put("updated_at", cursor.getString(cursor.getColumnIndex("updated_at")));
			contact.put("human_date", cursor.getString(cursor.getColumnIndex("human_date")));
			contact.put("thumbs", cursor.getString(cursor.getColumnIndex("thumbs")));
			contact.put("medium", cursor.getString(cursor.getColumnIndex("medium")));
			contact.put("full", cursor.getString(cursor.getColumnIndex("full")));
			contatcs.add(contact);
			cursor.moveToNext();
		}
		
		cursor.close();
		return contatcs;
	}
	
	public List<Annoucement> getAllContatcs() {
		List<Annoucement> contatcs = new ArrayList<Annoucement>();
		
		Cursor cursor = database.query(MyContactDb.TABLE_CONNTACTS, allColumns, null, null, null, null, null);
		cursor.moveToFirst();
		while (!cursor.isAfterLast()) {
			Annoucement contatc = cursorToComment(cursor);
			contatcs.add(contatc);
			cursor.moveToNext();
		}
		
		cursor.close();
		return contatcs;
	}

	private Annoucement cursorToComment(Cursor cursor) {
		Annoucement announcement = new Annoucement();
		announcement.setId(cursor.getLong(0));
		announcement.setContactId(cursor.getString(1));
		announcement.setTitle(cursor.getString(2));
		announcement.setDetails(cursor.getString(3));
		announcement.setStatus(cursor.getString(4));
		announcement.setCreated(cursor.getString(5));
		announcement.setUpadted(cursor.getString(6));
		return announcement;
	}
	
	public int ifDbAvailable(){
		database = myDbHelper.getWritableDatabase();
		Cursor cursor = database.query(MyContactDb.TABLE_CONNTACTS,new  String[]{MyContactDb.COLUMN_TITLE},null, null, null, null, null);
		
		if(cursor.getCount()>0) {
			cursor.close();
			return 1;
		}
		else{
			cursor.close();
			return 0;
		}
	}
	
	public int delete_prevDB(){
		database = myDbHelper.getWritableDatabase();
		database.delete(MyContactDb.TABLE_CONNTACTS, null, null);
		//database.close();
		return 1;
	}

}
