package com.booking;

import java.util.ArrayList;
import java.util.Scanner;

public class MoviebookingSystemclass {
private static ArrayList<MovieClass> moviedetails=new ArrayList();
private static ArrayList<ViewerClass> viewerdetails=new ArrayList();
Scanner s=new Scanner(System.in);
public void addMovie()
{
	System.out.println("enter the movie details to the system");
	System.out.println("enter movie name");
	String moviename=s.nextLine();
	System.out.println("enter the theater name");
	String theatrename=s.next();
	System.out.println("enter the available seats");
	int seats=s.nextInt();
	MovieClass movie=new MovieClass(moviename,theatrename,seats);
	moviedetails.add(movie);	
}
public void bookTicket()
{
	if(moviedetails.isEmpty())
	{
		System.out.println("Present no movies available...");
	}
	else {
		for(MovieClass movie:moviedetails)
		{
			System.out.println(movie.getMoviedetails());
		}
		System.out.println("Enter 1 to continue booking");
		if(s.nextInt()==1)
		{
			System.out.println("Enter your details...");
			System.out.println("Enter the your name");
			String name=s.next();
			System.out.println("Enter your mobileNumber");
			long mobileNumber=s.nextLong();
			System.out.println("Enter the movieId");
			String movieId=s.next();
			String ticketStatus=null;
			MovieClass movie1=null;
			boolean found=false;
			for(MovieClass movie:moviedetails)
			{
				if(movieId.equalsIgnoreCase(movie.getMovieId()))
				{
					found=true;
					if(movie.getAvailableseats()!=0)
					{
						movie.bookseat();
						ticketStatus="Booked";
						movie1=movie;
						break;
					}
					else {
						throw new yourInvalidExceptionReasonIs("House full no seats to book!");
					}
				}
			}
			if(!found)
			{
				throw new yourInvalidExceptionReasonIs("please check movie details once again..!");
			}
			ViewerClass viewer=new ViewerClass(name,mobileNumber,ticketStatus,movie1);
			viewerdetails.add(viewer);
			System.out.println("Viewer Id: "+viewer.getviewerid()+", Movie Id: "+viewer.getMovie().generatemovieid());
		}	
	}
}
public void cancelTicket()
{
	System.out.println("Enter the viewerId To cancel");
	String userviewerId=s.next();
	String mId=null;
	boolean condition=false;
	for(ViewerClass view:viewerdetails)
	{
		if(userviewerId.equalsIgnoreCase(view.getviewerid()))
		{
			mId=view.getMovie().generatemovieid();
			view.setTicketStatus("Cancelled");
			view.setMovie(null);
			condition=true;
		}
	}
	if(!condition)
	{
		throw new yourInvalidExceptionReasonIs("Movie is not booked on your ViewerId");
	}
	for(MovieClass md:moviedetails)
	{
		if(mId!=null)
		{
			if(mId.equalsIgnoreCase(md.generatemovieid()))
			{
				md.cancelseat();
			}
		}
	}
}
public void checkTicketStatus()
{
	System.out.println("Enter the ViewerId");
	String userViewerId=s.next();
	for(ViewerClass view:viewerdetails)
	{
		if(userViewerId.equalsIgnoreCase(view.getViewerId()))
		{
			System.out.println(view.getTicketStatus());
			break;
		}
	}
}
}

