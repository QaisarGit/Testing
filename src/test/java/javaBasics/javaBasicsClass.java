package javaBasics;

import java.util.Scanner;

import org.testng.annotations.Test;

public class javaBasicsClass {

	@Test(description = " largest word, Lesser words")
	public void javaBasics() {
		Scanner sc = new Scanner(System.in); // create Scanner object
		System.out.println("Enter a sentence to count words ");
		String sent = sc.nextLine();
		System.out.println("Your entered sentENCES are === " + sent);

		String[] words = sent.trim().split("\\s+");

		System.out.println("words   ===  " + words); 
		System.out.println("Total number of words: " + words.length);
		System.out.println("sentence length is ==== " + sent.length());

		String largestWord = "";
		largestWord = words[0];
		int index = 0;

		// if (words.length > 0) {
		// }
		// 3. Iterate through the array to find the largest word
		for (int i = 1; i < words.length; i++) {
			// Compare the length of the current word with the largest word found so far
			if (words[i].length() > largestWord.length()) {
				largestWord = words[i]; // Update if the current word is longer
				index = i;
			}
		}
		System.out.println("The largest word in the sentence is: " + largestWord);
		System.out.println("Its length is: " + largestWord.length());
		System.out.println("Largest word is at index :" + index);

		String lesserWord = "";
		lesserWord = words[0];
		int indexM = 0;

		for (int i = 1; i < words.length; i++) {

			if (words[i].length() < lesserWord.length()) {
				lesserWord = words[i];
				indexM = i;
			}

		}
		System.out.println("The lesserWord word in the sentence is: " + lesserWord);
		System.out.println("Its length is: " + lesserWord.length());
		System.out.println("lesserWord word is at index :" + indexM);
		sc.close();
	}

	// @Test(description = "Reversed words, Sentences")
	public void reversedWords() {
		System.out.println("Reversed words");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any word to get its reversed word ==");
		String str = sc.nextLine();
		System.out.println("You entered this \n" + str);
		String Revstr = "";

		for (int i = str.length() - 1; i >= 0; i--) {
			// Revstr+=str.charAt(i);
			Revstr = Revstr + str.charAt(i);
			// System.out.println(Revstr);
		}
		System.out.println("Reversed word is " + Revstr);
	}

	// @Test(description = " reversed word using String Builder")
	public void RevString() {

		System.out.println("Enter any word to reverse it ");
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();

		String revstr = new StringBuilder(str).reverse().toString();
		System.out.println("your original word" + str);
		System.out.println("Reveresed word" + revstr);

		String name = "Alice";
		int age = 30;
		String mess = String.format("My name is %s and I'm %d years old.", name, age);
		System.out.println(mess);
	}

	// @Test(description = "vowel or consonent letter")
	public void VowelConsonant() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any letter to find vowel or consonent");
		char ch = sc.next().charAt(0);
		System.out.println("entered char is :=: " + ch); 
		char lr=Character.toLowerCase(ch);
		
		if (lr == 'a'  || lr == 'e' || lr == 'i' || lr == 'o' 
				|| lr == 'u' ) {
			System.out.println(ch + " is  a vowel letter");
		}
		else {
			System.out.println(ch + " is a consonents letter");
		}

	}

	// @Test(description=" Convert char to String and String to Char")
	public void ChartoStringViceVersa() {

		char ch = 'A';
		String str = Character.toString(ch);
		System.out.println("Char to String:" + str);
		// Convert String to char
		String s = "Hello";
		char c = s.charAt(1);
		System.out.println("String to Char: " + c);

	}

//	@Test(description="Duplicate Characters in a String")
	public void DuplicateChar() {

	}

	//@Test(description = "palindrome string")
	public void Palindrome() {
		String str = "latat";
		int len = str.length();
		String rever = "";

		for (int i = str.length() - 1; i >= 0; i--) {
			rever = rever + str.charAt(i);
			System.out.println("reveresed ==" + rever);
		}
		if (str.equals(rever)) {
			System.out.println(str + "  is  a palindrome string ");
		} else {
			System.out.println(str + " is not a  palindrone");

		}
	}

}
