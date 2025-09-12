package program;

import java.util.*;

abstract class account {
	double amnt = 0.0;
	int num;

	abstract void balance1();

	abstract void deposite1();

	Scanner s1 = new Scanner(System.in);
}

class bank1 extends account {
	void balance1() {
		amnt = amnt + num;
		System.out.println("Available balance : " + amnt + "\n\n");
	}

	void deposite1() {

		
		num = s1.nextInt();
		System.out.println("\n\n");

	}
}

public class DailyProject {

	public static void main(String[] args) {

		bank1 b1 = new bank1();
		while (true) {
			System.out.println(" 1.Check Balance \n 2.Deposite Cash\n");
			System.out.print("Enter your choise : ");
			Scanner sc = new Scanner(System.in);
			int choise = sc.nextInt();
			switch (choise) {
			case 1:
				b1.balance1();
				break;

			case 2:
				System.out.print("enter a amount ");
				b1.deposite1();
				break;

			default:
				System.out.println("Invalid Please selcet correct choise");
			}
		}

	}

}
