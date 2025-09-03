package com.mobioapp.mitsubishi.utility;

public class Annoucement {
	
	private long id;
	private String contactId;
	private String title ;
	private String details;
	private String status;
	private String created_at ;
	private String updated_at ;
	private String human_date;
	private String thumbs;
	private String medium;
	private String full;
	
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getContactId() {
		return contactId;
	}
	public void setContactId(String contactId) {
		this.contactId = contactId;
	}
	public String getTitle() {
		return this.title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDetails() {
		return this.details;
	}
	public void setDetails(String details) {
		this.details = details;
	}
	public String getStatus() {
		return this.status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getCreated() {
		return this.created_at;
	}
	public void setCreated(String ceated) {
		this.created_at = ceated;
	}
	public String getUpdated() {
		return this.updated_at;
	}
	public void setUpadted(String update) {
		this.updated_at = update;
	}
	
	
	public String getHuman_date() {
		return human_date;
	}
	public void setHuman_date(String human_date) {
		this.human_date = human_date;
	}
	
	
	public String getThumbs() {
		return thumbs;
	}
	public void setThumbs(String thumbs) {
		this.thumbs = thumbs;
	}
	public String getMedium() {
		return medium;
	}
	public void setMedium(String medium) {
		this.medium = medium;
	}
	public String getFull() {
		return full;
	}
	public void setFull(String full) {
		this.full = full;
	}
	
	
	@Override
	public String toString() {
		
		return (title+""+created_at+""+details+"").toString();
	}

}
