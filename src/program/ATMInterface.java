package program;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ATMInterface {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int choise ;
		double amount=0.0;
		List<String>transaction=new ArrayList<>();
		
		do {
		System.out.println("\n  ---ATM MENU---");
		System.out.println("\n1.Transactions histrory");
		System.out.println("2.Withdraw");
		System.out.println("3.Deposite");
		System.out.println("4.Transfer");
		System.out.println("5.Quit");
		System.out.print("Enter your choise: ");
		choise=sc.nextInt();
		
		switch(choise)
		{
		case 1:
			System.out.println("Transactions histroy");
			if(transaction.isEmpty())
			{
				System.out.println("No Trancations yet.");
			}
			else
			{
				for(String record:transaction)
				{
					System.out.println(record);
				}
			}
			break;
			
		case 2:
			System.out.print("Enter withdraw Amount: ");
			double withdraw=sc.nextDouble();
			amount -=withdraw;
			transaction.add("Withdraw: ₹"+withdraw);
			System.out.println("Please Collect your card");
			break;
			
		case 3:
			System.out.print("Enter deposite Amount: ");
			double deposite=sc.nextDouble();
			amount +=deposite;
			transaction.add("Deposite: ₹"+deposite);
			System.out.println("Amount Deposite successfully");
			break;
			
		case 4:
			System.out.print("Enter Account number: ");
			String ac=sc.next();
			System.out.print("Enter Amount to transfer: ");
			double transfer=sc.nextDouble();
			if(transfer <=amount)
			{
				amount -=transfer;
				transaction.add("Transfer: ₹"+transfer+" to Account "+ac);
				System.out.println("Amount transfer successfully.");
			}
			else
				System.out.println("Insufficiant Balanace.");
			break;
			
		case 5:
		System.out.println("\nThankyou for using ATM!");
		break;
		
		default:
			System.out.println("Invalid choise! try again.");
		
		}
		}
		while(choise != 5);

	}

}
