package program;

import java.util.*;

public class onlineExamination {
	static String username = "user1";
	static String password = "Pass@123";
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		if (login()) {
			menu();
		} else
			System.out.println("Enter correct username and password");

	}

	static boolean login() {
		System.out.print("Enter your user name: ");
		String name = sc.next();
		System.out.print("Enter your password: ");
		String pass = sc.next();
		return name.equals(username) && pass.equals(password);
	}

	static void menu() {
		int choice;
		do {
			System.out.println("\n=>Online Examination");
			System.out.println("1.Update Profile and Password");
			System.out.println("2.Attending MCQ Exam");
			System.out.println("3.Logout");
			System.out.print("Enter your choice: ");
			choice = sc.nextInt();

		switch(choice)
		{
		case 1:
			updateProfile();
			break;
			
		case 2:
			exam();
			break;
			
		case 3:
			System.out.println("Logging Out...! Thank you.");
			break;
			
		}
		} while (choice != 3);

	}
		

	static void updateProfile()
	{
		System.out.print("Enter updated username: ");
		String upname = sc.next();
		username = upname;
		System.out.print("Enter updated password: ");
		String uppass = sc.next();
		password = uppass;
	}
	
	static void exam()
	{
		Thread timer=new Thread();
		int score=0;
		String []quetions= {
				"Q1. Which of the following is not a Java feature?\n1. Object-Oriented\n2. Use of Pointers\n3. Portable\n4. Dynamic",
				"Q2. Java is a: \n1. Programming Language\n2. OS\n3. Database\n4. None",
				"Q3. Which keyword is used to inherit a class in Java?\n1. super\n2. this\n3. extends\n4. import"};
		int [] answers= {2,1,3};
		
		System.out.println("Exam started! you have 30 sec.");
		long startTime=System.currentTimeMillis();
		long endTime=startTime + 30 *1000;
		
		for(int i=0;i < quetions.length;i++)
		{
			if(System.currentTimeMillis() > endTime)
			{
				System.out.println("Times up! Auto Submitting Exam");
				break;
			}
			System.out.println("\n" + quetions[i]);
			System.out.print("Your answer: ");
			int ans=sc.nextInt();
			
			
			if(ans == answers[i])
			{
				score++;
			}
		}
		System.out.println("\n Exam finish");
		System.out.println("Your Score: "+score);
		
	}
	
	
	}