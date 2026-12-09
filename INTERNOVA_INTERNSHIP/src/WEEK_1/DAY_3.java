package WEEK_1;
import java.util.Scanner;

public class DAY_3 {
      public static void main(String[] args) {
  	  
		Scanner sc = new Scanner(System.in);
		
		System.out.println("ENTER  FULL NAME");
		String name = sc.nextLine();
		
		System.out.println("ENTER THE AGE");
		int age = sc.nextInt();
    	sc.nextLine();
		
		System.out.println("ENTER THE COLLEGE NAME");
		String college = sc.nextLine();
		
		System.out.println("ENTER THE BRANCH");
		String branch = sc.nextLine();
		
		System.out.println("ENTER THE COLLEGE CITY NAME");
		String city = sc.nextLine();
		
		System.out.println("-----DETAILS-----");
		System.out.println(":" + name);
		System.out.println(":" + age);
		System.out.println(":" + college);
		System.out.println(":"+ branch);
		System.out.println(":" + city);
		
		sc.close();
	   	  
  	}
}	  