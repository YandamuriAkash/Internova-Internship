package WEEK_2;
import java.util.Scanner;
public class DAY_1 {
	
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter student name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter marks in Subject 1: ");
		int student1 = sc.nextInt();
		
		System.out.print("Enter marks in Subject 2: ");
		int student2 = sc.nextInt();
		
		System.out.print("Enter marks in Subject 3: ");
		int student3 = sc.nextInt();
		
		int total = student1 + student2 + student3;
		double percentage = total / 3.0;
		
		String result = (student1 >= 35 && student2 >= 35 && student3 >= 35) ? "PASS" : "FAIL";
		
		System.out.println("\\n----- Student Result -----");
		System.out.println("Student Name: " + name);
		System.out.println("Total Marks: " + total + " / 300");
		System.out.printf("Percentage: %.2f%%\\n", percentage);
		System.out.println("Result: " + result);
		sc.close();
	}
}


