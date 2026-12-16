package WEEK_2;

public class DAY_2 {
	public static void main(String[] args) {

		int sum = 0;
		System.out.println("Numbers from 1 to 100:");
		for (int i = 1; i <= 100; i++) {
			System.out.print(i + " ");
		}
		System.out.println("\nEven numbers:");
		int even = 2;
		while (even <= 100) {
			System.out.print(even + " ");
			even += 2;
		}
		System.out.println("\nOdd numbers:");
		int odd = 1;
		do {
			System.out.print(odd + " ");
			odd += 2;
		} while (odd <= 100);

		for (int i = 1; i <= 100; i++) {
			sum += i;
		}
		System.out.println("\nSum from 1 to 100: " + sum);
	}
}
