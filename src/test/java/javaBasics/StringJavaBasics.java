package javaBasics;

import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import org.testng.annotations.Test;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class StringJavaBasics {

	// @Test(description = "array Largest word/ lesser wored ")
	public void javaSix() {

		int index = 0; 
		System.out.println("java ====");
		Scanner sc = new Scanner(System.in); // create Scanner object
		System.out.println("Enter size of of an array");
		int size = sc.nextInt();
		int maxNum = 0;
		int index1 = 0;
		int minimum = 0;
		int[] numbers = new int[size];
		minimum = numbers[0];
		int siz1 = 0;

		System.out.println("Enter " + size + " integers:");
		for (int i = 0; i < size; i++) {
			System.out.print("Enter element " + (i + 1) + ":-- ");
			numbers[i] = sc.nextInt();
			if (numbers[i] > maxNum) {
				maxNum = numbers[i];
				index1 = i;

			}
		}
		System.out.println("Maximum nimber is " + maxNum + "\n This maximum 		Number is at position  " + index1);

	}

	// @Test
	public void MaximumStr() {
		System.out.println("Maximum str");
		String str = "Im not  do love to talkinggggg to u more than yours ";
		String[] word = str.trim().split("\\s+");
		System.out.println(word);
		String max = "";
		int Index = 0;
		String min = word[0];
		int index = 0;

		for (int i = 0; i < word.length; i++) {
			if (word[i].length() > max.length()) {

				max = word[i];
				Index = i;
			}

		}

		System.out.println("max  str is at  " + Index + " is " + max);
		// minimum word
		for (int j = 0; j < word.length; j++) {
			if (word[j].length() < min.length()) {
				min = word[j];
				index = j;
			}
		}

		System.out.println("min  str is at  " + index + " is " + min);

	}

	// @Test(description="letters revarsal <<<>>")
	public void LettersReverse() {

		System.out.println("reverse words============>>>>>>>>><<<<<<<");
		String originalStr = " hi dear this is my dear";
		StringBuilder strbuil = new StringBuilder(originalStr);
		strbuil.reverse();
		String reversedstr = strbuil.toString();

		System.out.println("originalStr " + originalStr);
		System.out.println("reversedstr " + reversedstr);
	}

	// @Test
	public void WordRverse() {
		System.out.println("word reversal");
		String origstr = "My progamming is good enough to join";
		String word[] = origstr.split("\\s+");
		StringBuilder strbiuld = new StringBuilder();
		for (int i = word.length - 1; i >= 0; i--) {
			strbiuld.append(word[i]);
			if (i > 0) {
				strbiuld.append(" ");
			}
		}
		System.out.println("Original sentence: " + origstr);
		System.out.println("Reversed sentence: " + strbiuld.toString());

	}

//	@Test(description = "reverse words using list , collections ")
	public void reverseCollections() {
		System.out.println(" reverse words using list and collections");
		String sent = "Java is a great programming language";
		List<String> words = Arrays.asList(sent.split("\\s+"));
		Collections.reverse(words);
		String reversedSent = String.join(" ", words);

		System.out.println("Original sentence: " + sent);
		System.out.println("Reversed sentence: " + reversedSent);

	}

	// @Test(description = "reverse using string builder")
	public void reverseSB() {

		String str = "i m writing somthing";
		String rev = new StringBuilder(str).reverse().toString();
		System.out.println("Reversed string is  == " + rev);

	}

//	@Test(description="string manipulation")
	public void StringManipulation() {
		System.out.println("string manipulations");
		String str = "my java programming language is enough to understand";
		System.out.println("string lower case ===== " + str.toLowerCase());
		System.out.println("string upper case ===== " + str.toUpperCase());
		System.out.println("string length/ characters  ===== " + str.length());
		String words[] = str.trim().split("\\s+");
		System.out.println("string words length ===== " + words.length);
		String largest = "";
		largest = words[0];
		int index = 0;

		for (int i = 0; i < words.length; i++)

		{
			if (words[i].length() > largest.length()) {
				largest = words[i];
				index = i;
			}
		}
		System.out.println("largest word is at " + index + " th position is  " + largest);
		System.out.println(" charachter at  4th position is " + str.charAt(4));
		System.out.println("Sub string  of sentence  at 3 is " + str.substring(5));
		System.out.println("Sub string  of words at 3 is " + words[3]);
		System.out.println("concat of sentences " + str.concat(" Loving all"));
		System.out.println("index of sentence == " + str.indexOf("va"));
		System.out.println("index of words == " + words[5]);
		System.out.println("replace()	sentences " + str.replace("java", "vaja"));
		System.out.println(str.concat(" kolkata"));
	}

//	@Test(description = "numbers manipulations even/odd")
	public void IntegersManipulation() {
		System.out.println("numbers manipulations ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter nay no ");
		int num = sc.nextInt();
		if (num % 2 == 0) {
			System.out.println(" Entered number " + num + " is an even numbers");
		} else {
			System.out.println("Entered  number " + num + " is  an <==odd==> numbers");
		}
	}

//	@Test(description = "vowel/consonents location")
	public void vowelConsonents() {
		String str = "I love my JAVA Programming";
		str = str.toLowerCase();
		System.out.println(str);
		String[] word = str.trim().split("\\s+");
		System.out.println("string " + str);
		System.out.println(str.length());
		// System.out.println(word.length);

		int index = str.charAt(0);
		char ch;
		int counta = 0;
		int loop = 0;
		char V;
		char A;
		int loop1 = 0;
		int loop2 = 0;

		for (int i = 0; i < str.length(); i++) {

			if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o'
					|| str.charAt(i) == 'u') {
				loop++;
				index = i;
				V = str.charAt(index);

				System.out.println(V + " vowels  found at position " + index);
				// System.out.println("array == value =\t "+V);

				// String []arr=new String[loop];

				// Arraylist <String> arrs=new Arraylist<String>(i);

				// arrs.add(V);
				System.out.println(" vowel items" + V);

				if (str.charAt(i) == 'a') {
					loop1++;
					index = i;
					System.out.println(" a found at " + index);
					System.out.println("a times " + loop1);
				} else if (str.charAt(i) == 'e') {
					loop2++;
					index = i;
					System.out.println(" e found at " + index);
					System.out.println("a times " + loop2);

				}

			}
			// System.out.println(" vowel items" + V);

			System.out.println(" vowels found  = " + loop + " times");

		}

		// String []words=str.trim().split("\s+");
		// String vowel="";
		// vowel=words[0];
		// String consonent="";
		// consonent=words[0];
		/*
		 * for (int i = 0; i < str.length(); i++) { if (str.charAt(i) == 'a') { counta =
		 * 0 + i; index = i; loop++; System.out.println(" a found  at position   " +
		 * index);
		 * 
		 * } System.out.println("Total number of a  that comes is = " + loop +
		 * " times ");
		 * 
		 * if(str.charAt(i) == 'e') { loop++; index = i;
		 * 
		 * System.out.println(" e found  at position   " + index);
		 * 
		 * } System.out.println("Total number of e  that comes is = " + loop +
		 * " times ");
		 * 
		 * if(str.charAt(i) == 'i') { loop++; index = i;
		 * 
		 * System.out.println(" i found  at position   " + index);
		 * 
		 * } System.out.println("Total number of i  that comes is = " + loop +
		 * " times ");
		 * 
		 * if(str.charAt(i) == 'o') { loop++; index = i;
		 * 
		 * System.out.println(" o found  at position   " + index);
		 * 
		 * } System.out.println("Total number of o  that comes is = " + loop +
		 * " times ");
		 * 
		 * if (str.charAt(i) == 'o') { loop++; index = i;
		 * 
		 * System.out.println(" u found  at position   " + index);
		 * 
		 * 
		 * } System.out.println("Total number of u  that comes is = " + loop +
		 * " times ");
		 * 
		 * 
		 * } System.out.println("Total number of a  that comes is = " + loop +
		 * " times "); System.out.println("string length  ==  " + str.length());
		 */
	}

	// @Test(description = "duplicate character")
	public void DuplicateChar() {

		/*
		 * String s = "cbcde fgaaabb"; //ArrayList<String> c = new ArrayList<String>();
		 * //c.add(s); //System.out.println("array is " + c);
		 * 
		 * String[] words = s.trim().split("\\s+");
		 * 
		 * String dup = words[0]; int loop = 0; String ch = ""; int index =0; int i;
		 * char chr =s.charAt(0);
		 * 
		 * //System.out.println("array ==== " + words);
		 * System.out.println("Length of an array / no of string == " + words.length);
		 * System.out.println("no of characters ===" + s.length());
		 * //System.out.println(" char at  7 is " + s.charAt(7)); for (i = 0; i <
		 * s.length(); i++) { // System.out.println(" value of i =="+i);
		 * //System.out.println(s.charAt(i)); if (s.charAt(i) == chr) { loop++; index =
		 * i; //System.out.println(" chr at location"+s.charAt(i));
		 * //System.out.println(" a location " + s.indexOf(chr));
		 * 
		 * System.out.println("index is =" + index); System.out.println("loopp is ==" +
		 * loop); System.out.println("chr  is " + chr);
		 * 
		 * //System.out.println("character " + chr + " found " + loop +
		 * " times at positon"); }
		 * 
		 * } System.out.println("character " + chr + " found " + loop +
		 * " times at positon");
		 */
////////////////
///
		String sentence = "Java is an object-oriented language.";
		char charToFind = 'a'; // The character we want to find

		// The counter variable from your code snippet
		int loop1 = 0;

		System.out.println("Searching for character '" + charToFind + "' in the sentence: " + sentence);
		System.out.println("------------------------------------------------------------------");

		// Loop through each character of the string
		for (int j = 0; j < sentence.length(); j++) {
			// Get the character at the current position
			char currentChar = sentence.charAt(j);

			// Check if the current character matches the one we are looking for
			if (currentChar == charToFind) {
				// Increment the counter
				loop1++;

				// Print the location where the character was found
				System.out.println("Found '" + currentChar + "' at position (index): " + j);
			}
		}

		System.out.println("------------------------------------------------------------------");

		// Your code snippet, used to print the final summary
		// Note: I'm using the original variable name 'chr' here for clarity,
		// which would need to be initialized in a real program, but it's
		// a good example of how your line of code fits in.
		char chrc = charToFind;
		System.out.println("character " + chrc + " found " + loop1 + " times at positon");

	}

	// @Test(description="more than one letters")
	public void morethanOne() {
		String str = "java programming is a fun to a guide";
		char two;
		int loop = 0;
		int index = 0;

		Map<Character, Integer> charCountMap = new HashMap<>();
		String inputString = "java programming is a fun to a guide";
		for (char ch : inputString.toCharArray()) {
			charCountMap.put(ch, charCountMap.getOrDefault(ch, 0) + 1);
		}
		System.out.println("Duplicate characters:");
		for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
			if (entry.getValue() > 1) {
				System.out.println(entry.getKey() + " (count: " + entry.getValue() + ")");

			}
		}
		// System.out.println(" key value = "+entry.getKey());

	}

	// @Test(description = " nexted for loop ")
	public void nextedfor() {

		String str = "i love java programming"; 
		char []charr=str.toCharArray();
		//System.out.println(charr);
		System.out.println(str.length());
		int index = 0;
		 char chr;
		 
		for (int i = 0; i < str.length(); i++) { 
			
			int loop = 1; 
			if (charr[i] == '0') continue; 
			 

				// System.out.println(" j value "+j);
				
				for (int j = i;j< str.length(); j++) { 
					if((charr[i]==charr[j])&& (charr[j]!=0)) {
						loop++;
						charr[j]='0';  
						index=j;

					}

					// chr = charr[i];
					// System.out.println("value of i "+str.charAt(j)+" at "+index);
					// System.out.println(chr);
					//if(chr>=2) {
				//	System.out.println("characters are " + chr + " at " + index);
					//}
					// System.out.println("character at j "+str.charAt(j)+" at position "+index+"
					// times ="+loop);

				

			}
				if( loop>1&& charr[i]!='0') {
			System.out.println("characters are " + charr[i] + " at " + index+" times == "+loop);
		}

		}
	}

	// @Test(description="loop repeated count")
	public void loopCountRepeatred() {

		String str = "I love java Programming in Java";
		System.out.println(str.length());
		int[] charr = new int[256];
		String str1 = str.toLowerCase().replaceAll("\\s", "");
		System.err.println("str1=====" + str1);
		System.out.println("length of str1 " + str1.length());

		int index = 0;
		int count = 0;

		for (int i = 0; i < str1.length(); i++) {
			char ch = str1.charAt(i);
			// System.out.println(" charr===== "+charr[ch]);

			// Use the character's ASCII value as an index and increment its count
			charr[ch]++;
			count++;
			System.out.println(" charr===== " + charr[ch]);
			// System.out.println("count===== "+count);
		}

		// Step 3: Loop through the frequency array to find repeated characters
		// System.out.println("Original String: " + str);
		System.out.println("Repeated characters and their counts:");

		for (int i = 0; i < charr.length; i++) {
			// Check if the count for a character is greater than 1
			if (charr[i] >= 2) {
				index = i;

				// Cast the index 'i' back to a character to print it
				char repeatedChar = (char) i;
				System.out.println("'" + repeatedChar + "' (Count: " + charr[i] + ")" + " at position " + index);
			}
		}

	}

	// @Test(description = "ASCII codes ")

	public void ASCII() {
		char ch1 = 'A';
		int asciiValue = ch1; // Java automatically converts the char to an int
		System.out.println("The ASCII value of '" + ch1 + "' is: " + asciiValue);

		char ch2 = 'a';
		int asciiValue2 = ch2;
		System.out.println("The ASCII value of '" + ch2 + "' is: " + asciiValue2);

		System.out.println("\n------------------------------------");

		// 2. Getting a character from an ASCII value (Explicit Type Casting)
		int asciiCode = 65;
		char characterFromCode = (char) asciiCode; // We must explicitly cast the int to a char
		System.out.println("The character for ASCII code " + asciiCode + " is: " + characterFromCode);

		System.out.println("\n------------------------------------");

		// 3. A practical example: printing all uppercase letters and their ASCII values
		System.out.println("ASCII values for uppercase letters (A-Z):");
		for (int i = 65; i <= 90; i++) {
			char currentCharacter = (char) i; // Convert the integer back to a character
			System.out.println(currentCharacter + " -> " + i);
		}

		System.out.println("\n------------------------------------");

		// 4. Another practical example: using a char from a string
		String message = "Hello";
		char firstChar = message.charAt(0);
		int asciiOfFirstChar = firstChar;
		System.out.println("The first character of '" + message + "' is '" + firstChar + "'");
		System.out.println("Its ASCII value is: " + asciiOfFirstChar);

		char fc = 'F';
		int as = fc;
		System.out.println("value of " + fc + " is " + as);

		char ch = 'z';
		int i = ch;

		System.out.println("value of " + ch + " is " + i);
		System.out.println();
	}

	
	// @Test(description="string manipulation")
	public void StringMani() {
		StringBuilder sb = new StringBuilder();
		sb.append("Hello");
		sb.append(" ");
		sb.append("World");
		// String result = sb.toString(); // "Hello World"\
		// System.out.println(result);
		sb.append("sdankmfdslndlskksda");
		sb.append(" ");
		sb.append("sdKLSDFDGBF;FBBF");
		sb.append(" ");
		// String res=sb.toString();
		// System.out.println(res);

		Scanner sc = new Scanner(System.in);
		System.out.println("enter any string ");
		String input = sc.nextLine();
		sb.append(input);
		String result1 = sb.toString();
		System.out.println(result1);
		String[] word = result1.trim().split("\\s+");
		System.out.println(word);
		System.out.println(word.length);
		String name = "Alice";
		int age = 30;
		String message = String.format("My name is %s and I'm %d years old.", name, age);
		if (name.equalsIgnoreCase(result1)) {
			System.out.println(name);
		}
		System.out.println(message);
	}

	// @Test(description = "pattern print")
	public void pattern() {

		int rows = 5;

		for (int i = 1; i <= rows; i++) {

			for (int j = 1; j <= i; j++) {

				System.out.print(" ** ");

			}

			System.out.println();

		}

	}

	// @Test(description = "reverse using for loop")
	public void reverseSTR() {

		String str = "i m writin g somthing";
		String rev = "";

		for (int i = str.length() - 1; i >= 0; i--) {
			rev = rev + str.charAt(i);

		}
		System.out.println(rev);
	}

	// @Test(description = "reverse and palindrom")
	public void reversePali() {
		palindromStr();
		palindromNum();
		NumStr();

	}

	static void palindromStr() {
		String str = "I am writing somthing special";
		StringBuilder sb = new StringBuilder(str);
		// String rev=sb.reverse().toString();
		String rev = new StringBuilder(str).reverse().toString();
		System.out.println("reversal words are  \n" + rev);

		String rev1 = "";
		String pli;

		for (int i = str.length() - 1; i >= 0; i--) {
			rev1 = rev1 + str.charAt(i);
		}
		System.out.println("reversal of str  " + rev);
		if (str == rev1) {
			System.out.println(" str is palindrom");
		} else {
			System.out.println("entered str is not palindrom");
		}
	}

	static void palindromNum() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number to check palindrome??");
		int n = sc.nextInt();
		// int n = 122;
		System.out.println("you entered number " + n);
		int num = n;
		int remindNum;
		int QuotientNum;
		int rev = 0;

		while (num > 0) {
			remindNum = num % 10;
			QuotientNum = rev * 10;
			rev = QuotientNum + remindNum;
			// rev=rev*10+num%10;
			// rev = rev * 10 + num % 10;
			num = num / 10;

		}
		if (n == rev) {
			System.out.println(n + "  is  a palindrome ");
		} else {
			System.out.println(n + " not  a palindrome");

		}

	}

	static void NumStr() {
		String str = "aca";
		String rev = "";
		for (int i = str.length() - 1; i >= 0; i--) {
			rev = rev + str.charAt(i);
		}
		System.out.println("reveresd str is " + rev);
		if (str == rev) {
			System.out.println("palindrome  hai" + rev);
		} else {
			System.out.println("not  a palindrome  " + rev);
		}
	}

	// @Test(description = "prime, fibonacci, armstrong(narcissistic ), leap year,
	// factorial no")
	public void VariablesNums() {

		// Fibonacci(14);
		// PrimeNum() ;
		// PrimeLoop();
		// ArstromgNum();
		LeapYear();

	}

	static void PrimeNum() {
		int num = 25;
		System.out.println(Math.sqrt(num));

		int number = 29; // You can change this number to test
		boolean isPrime = true;

		// Condition for non-prime numbers
		if (number <= 1) {
			isPrime = false;
		} else {
			// Check for divisors from 2 up to the number's square root
			for (int i = 2; i <= Math.sqrt(number); i++) {
				if (number % i == 0) {
					isPrime = false;
					break; // Exit the loop as soon as a divisor is found
				}
				// System.out.println(number);

			}
		}

		if (isPrime) {
			System.out.println(number + " is a prime number.");
		} else {
			System.out.println(number + " is not a prime number.");
		}
	}

	static void PrimeLoop() {
		// int num = 29; // you can change this number
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter nay no to check prime no ");
		int num = sc.nextInt();
		boolean isPrime = true;

		if (num <= 1) {
			isPrime = false; // 0 and 1 are not prime
		} else {
			for (int i = 2; i <= num / 2; i++) {
				if (num % i == 0) {
					isPrime = false;
					break;
				}
			}
		}

		if (isPrime) {
			System.out.println(num + " is a prime number.");
		} else {
			System.out.println(num + " is not a prime number.");
		}
	}

	static void Fibonacci(int N) {
		int n1 = 0;
		int n2 = 1;

		for (int i = 0; i < N; i++) {
			// Print the number
			// System.out.print(n1 + "\t");

			// Swap
			int n3 = n2 + n1;
			n1 = n2;
			n2 = n3;
			System.out.print(n1 + "\t");
			System.out.println(N);

		}
	}

	static void ArstromgNum() {

		int num = 153;
		int temp = num;
		int result = 0;
		int reminder;
		int digitLen = String.valueOf(num).length();

		System.out.println(digitLen + "= String.valueOf(num).length()");
		while (num != 0) {
			reminder = num % 10;
			result += Math.pow(reminder, digitLen);
			num /= 10;
			System.out.println("digit==========" + reminder);
			System.out.println("digits  ==========" + digitLen);
			System.out.println(result);

		}
		System.out.println(temp + (result == temp ? " is Armstrong" : " is not Armstrong"));
	}

	static void LeapYear() {
		// final String ANSI_GREEN = "\u001B[32m";

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any year to check leap year");
		int year = sc.nextInt();
		if ((year % 4 == 0) && (year % 100 != 0) || (year % 400 == 0)) {
			String ANSI_GREEN = "\u001B[32m";

			System.out.println(ANSI_GREEN + "LEAP YEAR  == " + year);

		} else {
			System.err.println("not a leep year " + year);

		}
	}

	// @Test(description = "max/min, sum, reverse , count character in an array")
	public void Arrays() {
		// maxMin();
		// SumNum();
		// countChar();
		// ReverseEle();
		// BubbleSort();
		Merge();
	}

	static void maxMin() {
		int[] arr = { 23, 44, 55, 22, 11, 77 };
		int max = arr[0];
		int min = arr[0];

		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
			if (arr[i] < min) {
				min = arr[i];
			}
		}
		System.out.println("Maximum no is " + max);
		System.out.println("Minimum no is " + min);

	}

	static void SumNum() {
		int arr[] = { 34, 66, 33, 22, 66, 88, 10, };
		float sum = 0;
		double aver = 0;
		for (int i = 1; i < arr.length; i++) {
			sum = sum + arr[i];
			// aver=sum/arr.length;
		}
		// aver=sum/arr.length;

		System.out.println("total is  ====" + sum);
		System.out.println("Average of eleemnts " + sum / arr.length);
	}

	static void Average() {
		int arr[] = { 34, 66, 33, 22, 66, 88, 0, };

	}

	static void countChar() {
		int arr[] = { 34, 66, 33, 22, 66, 88, 0, };
		int len = arr.length;
		System.out.println(" count elements " + len);

	}

	static void ReverseEle() {
		int[] numbers = { 10, 20, 30, 40, 50 };
		String str[]={"sasd","saddsasd","sdassd"};
		System.out.println("Original array elements:");
		for (int i = 0; i < numbers.length; i++) {
			System.out.print(numbers[i] + " ");
		}
		System.out.println(); // New line for better formatting

		System.out.println("Array elements in reverse order:");
		for (int i = numbers.length - 1; i >= 0; i--) {
			System.out.print(numbers[i] + " ");
		}
		System.out.println();
	}

	//@Test(description = "array== search, sort , merge ")
	public void ArraysSort() {

		// BubbleSort();
		//Merge();
		Search() ;
	}

	static void BubbleSort() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of an array ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter Eleemnts ");
		for (int i = 0; i < n; i++) {
			System.out.println("Enter Eleemnt for : " + (i + 1) + " position ");

			arr[i] = sc.nextInt();
		}
		for (int i = 0; i < n; i++) {
			System.out.println();
			System.out.println("Eleemnts are " + arr[i] + " \t");
			System.out.println();

		}

	}

	static void SelectionSort() {

	}

	static void QuickSort() {

	}

	static void Merge() {

		int arr[] = { 33, 22, 11, 55, 77 };
		int arr0[] = { 88, 99, 00 };
		int sum[];
		for (int i = 0; i < arr.length; i++) {
			System.out.println("array are " + arr[i]);

		}
		System.out.println("array are " + Arrays.toString(arr));
		Arrays.sort(arr);
		System.out.println("sorted ===" + arr);
		System.out.println("sorted array " + Arrays.toString(arr));

		System.out.println("=================************&&&&&&&=====================");
		int arr1[] = { 10, 20, 30 };
		int arr2[] = { 40, 50, 60, 70 };
		int l1 = arr1.length;
		int l2 = arr2.length;
		int l3 = l1 + l2;
		int arr3[] = new int[l3];
		for (int i = 0; i < l1; i = i + 1) {
			arr3[i] = arr1[i];
		}
		for (int i = 0; i < l2; i = i + 1) {
			arr3[l1 + i] = arr2[i];
		}

		System.out.println("Final array is    " + Arrays.toString(arr3));
	}

	static void Search() {
		int []arr=  {22,33,11,77,90,1,4};
		int key=1;
		int temp=0;
		int index=-1;
		 int i;
		for( i=0;i<arr.length;i++) {
			if(arr[i]==key) {
				index=i;
				 break;
				//System.out.println(key+" found at "+index); 
			}
			 
		}
		if(index!=-1) {
		System.out.println(key+" found at "+(index+1)+" th position"); 
		}
		else {
		
			System.err.println(" NOT FOUND  ");
		} 
  
	}

	static void StaticQueue() {

	}

	static void ArrayList() {

	}

	static void LinkedList() {

	}

	static void HashMap() {

	}

	static void HashSet() {

	}

	
	

	@Test(description = "Exceptional Handling,try catch, finally, custom exception")
	public void Exceptional() {
		 TryCatchFinally();
		//TryCatch();

	}

	static void TryCatchFinally() {
		
		
		
		  try {
	            int result = 10 / 0; // This will cause an ArithmeticException (division by zero)
	            System.out.println("Result: " + result);
	        } catch (ArithmeticException e) {
	            System.out.println("Caught an ArithmeticException: " + e.getMessage());
	        } finally {
	            System.out.println("Second finally block executed.");
	        }

	}

	public static void TryCatch() {
		System.out.println("Public static void ");
	}

	
	
	@Test(description = "tree, graphs, Dynamic programming Problems,")
	public void TreesGraphs() {
		Trees();
	} 

	static void Trees() {
		

	}

	static void Graphs() {

	}

	static void DynamicProgramming() {

	}

	@Test(description = "Multithreading ")
	public void MultiThread() {

	}

	static void Synchronization() {

	}

	@Test(description = "File input output")
	public void FileInputOutPut() {

	}

	static void ReadfromWriteto() {

	}

	@Test(description = "Networking==simple client using sockets")

	public void SimpleClient() {

	}

	static void FileInput() {

	}

	@Test(description = "GUI Progamming using swing or jacvaFX")
	public void GUIPrograms() {

	}

	static void GuiPrograms() { 

	}
	
	
	

}
