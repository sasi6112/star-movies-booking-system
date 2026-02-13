package com.booking;

public class ViewerClass {
	private String viewerId;
	private String name;
	private long mobileNumber;
	private String ticketStatus;
	private MovieClass movie;

	public ViewerClass(String name, long mobileNumber,String ticketStatus ,MovieClass movie) {
		this.name = name;
		this.mobileNumber = mobileNumber;
		this.ticketStatus =ticketStatus;
		this.viewerId = getviewerid();
		this.movie=movie;
	}

	public String getviewerid() {
		long ld = mobileNumber % 1000;
		return name.substring(0, 3) + ld;
	}
	public String getViewerdetails() {
     
		return "ViewerClass [viewerId=" + viewerId + ", name=" + name + ", mobileNumber=" + mobileNumber
				+ ", ticketStatus=" + ticketStatus + "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getTicketStatus() {
		return ticketStatus;
	}

	public void setTicketStatus(String ticketStatus) {
		this.ticketStatus = ticketStatus;
	}

	public String getViewerId() {
		return viewerId;
	}

	public MovieClass getMovie() {
		return movie;
	}

	public void setMovie(MovieClass movie) {
		this.movie = movie;
	}

	public void setViewerId(String viewerId) {
		this.viewerId = viewerId;
	}
	
}
