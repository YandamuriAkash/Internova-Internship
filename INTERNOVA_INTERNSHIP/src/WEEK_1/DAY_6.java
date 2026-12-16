package WEEK_1;
import java.util.Scanner;

public class DAY_6 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter an integer: ");
		int intValue = sc.nextInt();
		
		System.out.print("Enter a float value: ");
		float floatValue = sc.nextFloat();
		
		System.out.print("Enter a double value: ");
		double doubleValue = sc.nextDouble();
		
		System.out.println("\n----- Original Values -----");
		System.out.println("Integer: " + intValue);
		System.out.println("Float: " + floatValue);
		System.out.println("Double: " + doubleValue);
		
		// Implicit casting
		
		double intToDouble = intValue;
		double floatToDouble = floatValue;
		
		// Explicit casting
		
		int doubleToInt = (int) doubleValue;
		float doubleToFloat = (float) doubleValue;
		
		System.out.println("--- After Type Casting ---");
		System.out.println("int to double (implicit): " + intToDouble);
		System.out.println("float to double (implicit): " + floatToDouble);
		System.out.println("double to int (explicit): " + doubleToInt);
		System.out.println("double to float (explicit): " + doubleToFloat);
		
		sc.close();
		
	}
}