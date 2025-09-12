package program;

import java.util.Random;
import java.util.*;

public class onlineReservationSystem {

	static String storedUserName = "user1";
	static String StoredPassword = "Pass@123";
	static Scanner sc = new Scanner(System.in);
	static List<String>Reservations=new ArrayList<>();

	public static void main(String[] args) {

		if (login()) {
			int choise;
			do {
				System.out.println("\n*-*- Welcome To Online Reservation -*-*");
				System.out.println("1.Make Reservation");
				System.out.println("2 Cancel Reservation");
				System.out.println("3.Exit\n");
				System.out.print("Enter your Choise: ");

				choise = sc.nextInt();
				sc.nextLine();

				switch (choise) {

				case 1:
					Reservation();
					break;

				case 2:
					Cancellation();
					break;

				case 3:
					System.out.println("Thankyou for visit online reservation");
					break;
				}
			} while (choise != 3);

		} else {
			System.out.println("Login Failed! Please Try Again..");
		}

	}

	static boolean login() {
		System.out.print("Enter your Username: ");
		String Username = sc.next();
		System.out.print("Enter your password: ");
		String Password = sc.next();
		return Username.equals(storedUserName) && Password.equals(StoredPassword);
	}
	
	
	static void Reservation()
	{
		System.out.print("Enter passeneger name: ");
		String name = sc.next();
				
		System.out.print("Enter your location: ");
		String to = sc.next();

		System.out.print("Enter destination location: ");
		String from = sc.next();
		
		System.out.print("Train Number: ");
		String trainNo = sc.next();
		
		System.out.print("Enter Class Type: ");
		String classType = sc.next();
		
		String pnr=generatePNR();
		String reservation="name: "+name+" TrainNumber: "+trainNo+" PNR: "+pnr;
		Reservations.add(reservation);
	
		System.out.println("\nReservationm sucessfully");
		System.out.println(reservation);
		}
	
	static void Cancellation()
	{
		System.out.print("Enter your PNR number: ");
		String pnr=sc.next();
		
		boolean found=false;
		
		for(String res:Reservations)
		{
			if(res.contains(pnr))
			{
				System.out.print("do you want to cancel reservation? (Yes/No): ");
				String comfirm=sc.next();
				if(comfirm.equalsIgnoreCase("yes"))
				{
					Reservations.remove(res);
					System.out.println("\nReservation cancelled");
				}
				else
				{
					System.out.println("Cancellation failed");
				}
				found=true;
				break;
			}
		}
		if(!found)
		{
			System.out.println("Enetr valid PNR number");
		}
	}
	public static String generatePNR() {
	    Random rand = new Random();
	    long pnr = 1000000000L + (long)(rand.nextDouble() * 8999999999L); 
	    return String.valueOf(pnr);
	}

}
