package com.booking;

import java.util.Scanner;

public class Mainclass {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		MoviebookingSystemclass movie=new MoviebookingSystemclass();
		while(true) {
		System.out.println("Choose The Option");
		System.out.println("1. To Add The Movie \n 2. To bookTicket \n 3. To CancelTicket \n 4. To CheckStatus \n 5.Exit");
		switch(s.nextInt())
		{
		case 1:
			
			movie.addMovie();
			System.out.println("Movie added sucessfully..");
			break;
		case 2:
			movie.bookTicket();
			System.out.println("Movie Ticket booked sucessfully..");
			break;	
		case 3:
			movie.cancelTicket();
			System.out.println("Movie Ticket cancelled sucessfully..");
			break;
		case 4:
			movie.checkTicketStatus();
			break;
		case 5:
			System.out.println("Existed..");
			break;
		default:
			System.out.println("Invalid Choice");
			break;
		}
		}
		
		
	}

}
