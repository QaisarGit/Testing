package javaBasics;

import java.util.Arrays;
import java.util.Scanner;

import org.testng.annotations.Test;

public class IntegersBasics {
	// static int size;
	static int index = 0;
	static int index1 = 0;
	static int max = 0;
	static int i;
	static int size = 0;
	// static int []numbers=new int[size];

	// @Test(description="Maximum number")
	public void MaxMinTest() {
		System.out.println("max ====min ====");

		MaxNum();
	}

	static void MaxNum() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Max Min method");

		System.out.println("enter no of ellements you want to enter");
		size = sc.nextInt();
		int[] numbers = new int[size];

		for (i = 0; i < size; i++) {

			System.out.println("Enter element for " + (i + 1) + " th position :===");
			numbers[i] = sc.nextInt();

			// System.out.println("numbers are"+numbers[i]);

		}

		for (i = 0; i < size; i++) {
			System.out.println("Elements are at " + i + " position is " + numbers[i]);

		}
		for (i = 0; i < size; i++) {
			if (numbers[i] > max) {
				max = numbers[i];
				index = i;
			}

		}
		System.out.println("MAXIMUM number is " + max + " at " + (index + 1) + " position");
		System.out.println("\n========================\n");
	}

//	@Test(description = "minimum number")
	public void MinNum() {
		System.out.println("minimum no's ======");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of an array");
		size = sc.nextInt();

		System.out.println("yourn arra size would be " + size);
		int[] number = new int[size];

		for (i = 0; i < size; i++) {
			System.out.println("Enter Elements for " + i + " th position");
			number[i] = sc.nextInt();
			System.out.println("Eleemnt at " + (i + 1) + " position is " + number[i]);
			// System.out.println("Array is "+number[i]);

		}
		int min = number[0];

		for (i = 1; i < number.length; i++) {

			System.out.println("Elements are " + number[i]);
			if (number[i] < min) {
				min = number[i];
				index1 = i;
				System.out.println("numbers are " + number[i]);

				System.out.println(min);

			}

		}
		System.out.println(index1);
		System.out.println("minimum no is " + min + " at position " + index1);
	}

	// @Test(description="minimum no ")
	public void minnum() {
		int[] numbers = { 45, 120, 89, 34, 76, 50 };

		// Handle the case of an empty array
		if (numbers.length == 0) {
			System.out.println("The array is empty.");
			return;
		}

		// Initialize the minimum number with the first element of the array
		int minimumNumber = numbers[0];

		// Loop through the rest of the array
		for (int i = 1; i < numbers.length; i++) {
			// Compare current element with the minimum number
			if (numbers[i] < minimumNumber) {
				// If it's smaller, update the minimum number
				minimumNumber = numbers[i];
			}
		}

		System.out.println("The minimum number in the array is: " + minimumNumber);
	}

	// @Test(description = "factorial no")

	public void factorial() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any no to find its factorial");
		int fact = sc.nextInt();
		int facto = 1;
		for (int i = 1; i <= fact; i++) {
			facto = facto * i;
			// System.out.println("facto ====" + facto);
			// System.out.println("fact==== "+fact);

		}
		System.out.println("facto  ==== " + facto);
	}

	// @Test(description = "prime number")
	public void primeNo() {
		int num = 23;
		boolean isPrime = true;

		if (num <= 1) {
			isPrime = false;
		} else {
			for (int i = 2; i <= Math.sqrt(num); i++) {
				if (num % i == 0) {
					isPrime = false;
					break;
				}
			}
		}
		if (isPrime) {
			System.out.println(num + " is a Prime Number.");
		} else {
			System.out.println(num + " is NOT a Prime Number.");
		}
	}

	// @Test(description="prime no ")
	public void primeN() {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any no to find its prime ");

		int num = sc.nextInt();

		if (num % 2 == 0 || num % 3 == 0 || num % 5 == 0 || num % 7 == 0) {
			System.out.println("entered no " + num + " is not a prime no ");
		} else {
			System.out.println(num + " is  a prime no ");
		}

	}

	// @Test(description = "fibonacci no")
	public void fibonacciNo() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any term upto add fibonacci no's");
		int n = sc.nextInt();
		int firstTerm = 0;
		int secondTerm = 1;
		int nextTerm = 0;

		System.out.println("Fibonacci series up to " + n + " terms:");

		for (int i = 0; i < n; i++) {

			// System.out.print(firstTerm + " ");
			// System.out.print(secondTerm +" ");

			// Calculate the next term
			nextTerm = firstTerm + secondTerm;
			// Update for the next iteration
			firstTerm = secondTerm;
			secondTerm = nextTerm;
			System.out.println("next term === " + nextTerm);
		}

		System.out.println("summation of all  terms is  === " + nextTerm);

	}

	// @Test(description="Leap year")
	public void LeapYear() {

		System.out.println("Enter any year to check leap year");
		Scanner sc = new Scanner(System.in);

		int year = sc.nextInt();

		if (((year % 4 == 0) && (year % 100 != 0)) || (year % 400 == 0)) {

			System.out.println(year + " is  a leap year ");

		} else {

			System.out.println(year + " \n is not  a leap year");

		}

	}

//	@Test(description="palindrome ")
	public void palindrome() {
		int num = 13351;
		int orig = num;
		// int digit;
		int reverse = 0;

		while (num != 0) {
			int digit = num % 10;
			reverse = reverse * 10 + digit;
			num /= 10;

		}

		if (orig == reverse) {

			System.out.println(orig + " is  a palindrome " + reverse);
		} else {
			System.out.println(orig + " is not a palindrome " + reverse);
		}
	}

	// @Test(description = "maximum/ minimum numbers 3/ 7")
	public void MaxMinNumbers() {
		int a = 10, b = 25, c = 15;
		int largest = Math.max(a, Math.max(b, c));
		int minimum = Math.min(a, Math.min(b, c));

		System.out.println("The largest number is (using Math.max): " + largest);
		System.out.println("The largest number is (using Math.min): " + minimum);
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how manyy numbers ");
		int size = sc.nextInt();
		int[] numbers = new int[size];
		// int lesser=0;
		int index = 0;
		int index1 = 0;
		int lesser = numbers[0];
		int upper = 0;
		upper = numbers[0];
		for (int i = 0; i < size; i++) {
			System.out.println("Enter numbers :" + i);
			numbers[i] = sc.nextInt();
		}
		System.out.println("entered numbers are :===");
		for (int i = 0; i < numbers.length; i++) {
			System.out.println(numbers[i]);

		}
		for (int i = 0; i < numbers.length; i++) {
			if (numbers[i] > upper) {
				upper = numbers[i];
				index = i;
			}
		}

		System.out.println("largest number is " + upper + " at podsition " + index);

		for (int i = 0; i < numbers.length; i++) {
			if (numbers[i] < lesser) {
				lesser = numbers[i];
				index1 = i;
			}
		}
		System.out.println("lesser number using for loop is " + lesser + "at position " + index1);

		Arrays.sort(numbers);
		System.out.println("lesser number using arrays sort is " + numbers[0]);
	}

	@Test(description = "conversion of binary no to decimal ")
	public void TwoBinary() {
		String binaryNum = "1110001";
		int decimalNum = 0;
		int power = 0;

		// Iterate from the rightmost digit (least significant bit)
		System.out.println("binary number =" +binaryNum+"length of binary"+binaryNum.length()) ;
		 
		for (int i = binaryNum.length()-1 ; i >= 0; i--) {
			int digit = Character.getNumericValue(binaryNum.charAt(i)); // Get the numeric value of the character

			// If the digit is '1', add 2^power to the decimal number
			if (digit == 1) {
				decimalNum += Math.pow(2, power);
			}
			power++; // Increment power for the next digit
		}

		System.out.println("Binary: " + binaryNum);
		System.out.println("Decimal: " + decimalNum);

		char dig='3';
		int temp=Character.getNumericValue(dig);
		System.out.println("temp value is == "+temp);
		
		System.out.println(dig += Math.pow(2, power));
		
		System.out.println(dig += Math.pow(2, power));
	}

}
