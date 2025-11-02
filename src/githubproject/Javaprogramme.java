package githubproject;

import java.util.Scanner;

public class Javaprogramme {

	public static void main(String[] args) {
		int age;
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter the age");
		 age=sc.nextInt();
		 if(age>=18 && age <=90)
		 {
			 System.out.println( "The person is eligible to vote");
		 }
		 else
		 { System.out.println( "The person is not eligible to vote");
			 
		 }


	}

}
