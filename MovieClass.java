package com.booking;

public class MovieClass {
	private String movieId;
	private String movieName;
	private String theatrename;
	private int totalseats;
	private int availableseats;
	public MovieClass(String movieName, String theatrename, int totalseats) {
		this.movieName = movieName;
		this.theatrename = theatrename;
		this.totalseats = totalseats;
		this.movieId=generatemovieid();
		this.availableseats=totalseats;
	}
	public void bookseat()
	{
		if(availableseats>0)
		{
			availableseats=availableseats-1;
		}
	}
	public void cancelseat()
	{
		if(availableseats<totalseats)
		{
			availableseats++;
		}
	}
	public String generatemovieid()
	{
		return movieName.substring(0,2)+this.totalseats;
	}
	public String getMoviedetails()
	{
		return "MovieClass [movieId=" + movieId + ", movieName=" + movieName + ", theatrename=" + theatrename
				+ ", totalseats=" + totalseats + ", availableseats=" + availableseats + "]";
	}
	public String getMovieId() {
		return movieId;
	}
	public void setMovieId(String movieId) {
		this.movieId = movieId;
	}
	public String getMovieName() {
		return movieName;
	}
	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}
	public String getTheatrename() {
		return theatrename;
	}
	public void setTheatrename(String theatrename) {
		this.theatrename = theatrename;
	}
	public int getTotalseats() {
		return totalseats;
	}
	public void setTotalseats(int totalseats) {
		this.totalseats = totalseats;
	}
	public int getAvailableseats() {
		return availableseats;
	}
	public void setAvailableseats(int availableseats) {
		this.availableseats = availableseats;
	}
}
