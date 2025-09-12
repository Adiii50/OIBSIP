1package program;

import java.util.*;
abstract class structure
{
	abstract void deposite(double amount);
	abstract void withdraw(double amount);
}

class bank extends structure
{

	Scanner s1 = new Scanner(System.in);
	

	void deposite(double amount) {
		System.out.println("Enter your deposite amount ");
		int dep;
		dep = s1.nextInt();
		amount = amount + dep;
		System.out.println("available balance = " + amount);
	}

	void withdraw(double amount) {
		System.out.println("Enter your withdraw amount ");
		int wid;
		wid = s1.nextInt();
		if (amount >= wid) {
			amount = amount - wid;
			System.out.println("available balance = " + amount);
		} else {
			System.out.println("Insufficient Balance......");
		}
	}
}

class HDFC extends bank
{
	HDFC()
	{
		System.out.println("* * * *Welcome to bank * * * *");
	}
	void deposite()
	{
		super.deposite(0);
	}
	void withdraw()
	{
		super.withdraw(0);
	}
}
class IPPB extends bank
{
	void deposite() {
		super.deposite(0);
	}
	void withdraw()
	{
		super.withdraw(0);
	}
}
public class MiniProject {

	public static void main(String [] args) {
		
		HDFC b1 = new HDFC();
		double amount;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a amount");
		amount = sc.nextDouble();
		System.out.println("1.deposite\n2.withdraw");
		System.out.println("Enter your choise");
		int ch;
		ch = sc.nextInt();

		switch (ch) {
		case 1:

			b1.deposite(amount);
			break;

		case 2:

			b1.withdraw(amount);
			break;

		default:

			System.out.println("Invalid");

		}

	}

}
