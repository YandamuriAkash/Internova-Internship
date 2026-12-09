package WEEK_1;
import java.util.Scanner;
public class DAY_4 {
   public static void main(String[] args) {
	
	   Scanner sc = new Scanner(System.in);
	   
	   System.out.println("ENTER THE NUMBERS");
	   double num1 = sc.nextDouble();
	   double num2 = sc.nextDouble();
	   
	   System.out.println("ADDITION" + ":" + (num1 + num2));
	   System.out.println("SUBTRACTION" + ":" + (num1 - num2));
	   System.out.println("MULTIPLICATION" + ":" + (num1 * num2));
	   
	   if(num2 != 0 ) {
		   System.out.println("DIVISION" + ":" + (num1/num2));
		   System.out.println("MODULUS" + ":" + (num1%num2));
	   } else {
		   System.out.println("DIVISION INVALID");
		   System.out.println("MODULUS INVALID");
		   
	   }
}
}
