package JavaPractice;
import java.util.Scanner;

public class ForLoop {

	public static void NaturalSum() {
	    Scanner sc = new Scanner(System.in);

	    System.out.println("Enter number:");
	    int num = sc.nextInt();

	    int sum = 0;

	    for (int i = 1; i <= num; i++) {
	        sum += i;
	    }

	    System.out.println("Sum of " + num + " natural numbers is: " + sum);
	}
	
	public static void ReverseNumber() {
	    Scanner sc = new Scanner(System.in);

	    System.out.println("Enter number:");
	    int num = sc.nextInt();

	    int rev = 0;

	    for (int temp = num; temp != 0; temp = temp / 10) {
	        int digit = temp % 10;
	        rev = rev * 10 + digit;
	    }

	    System.out.println("Reverse of " + num + " is: " + rev);
	}
	
	public static void PalindromeNumber() {
	    Scanner sc = new Scanner(System.in);

	    System.out.println("Enter number:");
	    int num = sc.nextInt();

	    int rev = 0;

	    for (int temp = num; temp != 0; temp = temp / 10) {
	        int digit = temp % 10;
	        rev = rev * 10 + digit;
	    }

	    if (rev == num) {
	        System.out.println(num + " is a Palindrome number");
	    } else {
	        System.out.println(num + " is NOT a Palindrome number");
	    }
	}


}
