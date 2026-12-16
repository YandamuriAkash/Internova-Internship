package WEEK_2;

import java.util.Scanner;

public class DAY_6 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[][] matrix = new int[3][3];
		int sum = 0;
		for (int r = 0; r < 3; r++)
			for (int c = 0; c < 3; c++) {
				System.out.print("Enter element [" + r + "][" + c + "]: ");
				matrix[r][c] = sc.nextInt();
				sum += matrix[r][c];
			}
		System.out.println("\\n3 x 3 Matrix:");
		for (int r = 0; r < 3; r++) {
			for (int c = 0; c < 3; c++)
				System.out.print(matrix[r][c] + "\\t" + " ");
			System.out.println();
		}
		System.out.println("Sum of all elements: " + sum);
		sc.close();
	}
}
