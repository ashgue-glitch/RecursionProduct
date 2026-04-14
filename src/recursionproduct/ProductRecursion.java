package recursionproduct;

import java.util.Scanner;

public class ProductRecursion {

    // Recursive method to calculate product
    public static int product(int[] numbers, int index) {

        // BASE CASE (stop condition)
        if (index == numbers.length) {
            return 1;
        }

        // RECURSIVE CALL
        return numbers[index] * product(numbers, index + 1);
    }

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
			int[] numbers = new int[5];

			System.out.println("Enter 5 numbers:");

			// Get user input
			for (int i = 0; i < 5; i++) {
			    System.out.print("Number " + (i + 1) + ": ");
			    numbers[i] = input.nextInt();
			}

			// Call recursive method
			int result = product(numbers, 0);

			System.out.println("Product of the numbers is: " + result);
		}
    }
}
