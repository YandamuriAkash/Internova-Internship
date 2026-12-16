package WEEK_1;

public class DAY_5 {
	public static void main(String[] args) {
		// Implicit

		int a = 10;
		double b = a;
		System.out.println("Before" +":"+ a);
		System.out.println("AFTER"+":"+ b);

		// Explicit

		double c = 10.75;
		int d = (int) c;
		System.out.println("Before" +":"+c);
		System.out.println("AFTER"+":"+d);

		// Char to Int

		char ch = 'A';
		int num = ch;
		System.out.println(num);

		// Int to Char

		int nums = 66; // ASCII value 66 = B
		char cha = (char) nums;
		System.out.println(cha);

	}
}
