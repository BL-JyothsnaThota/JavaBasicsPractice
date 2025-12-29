package JavaPractice;
import java.util.Scanner;
public class Switch {

	public static void CheckVowelOrConsonant() {
	    Scanner sc = new Scanner(System.in);

	    System.out.println("Enter a character:");
	    char ch = sc.next().toLowerCase().charAt(0);

	    switch (ch) {
	        case 'a':
	        case 'e':
	        case 'i':
	        case 'o':
	        case 'u':
	            System.out.println(ch + " is a Vowel");
	            break;

	        default:
	            // Only letters should be consonant
	            if (ch >= 'a' && ch <= 'z') {
	                System.out.println(ch + " is a Consonant");
	            } else {
	                System.out.println("Invalid input");
	            }
	    }
	}

	public static void PrintMonthName() {
	    Scanner sc = new Scanner(System.in);

	    System.out.println("Enter month number (1-12):");
	    int month = sc.nextInt();

	    switch (month) {
	        case 1:
	            System.out.println("January");
	            break;

	        case 2:
	            System.out.println("February");
	            break;

	        case 3:
	            System.out.println("March");
	            break;

	        case 4:
	            System.out.println("April");
	            break;

	        case 5:
	            System.out.println("May");
	            break;

	        case 6:
	            System.out.println("June");
	            break;

	        case 7:
	            System.out.println("July");
	            break;

	        case 8:
	            System.out.println("August");
	            break;

	        case 9:
	            System.out.println("September");
	            break;

	        case 10:
	            System.out.println("October");
	            break;

	        case 11:
	            System.out.println("November");
	            break;

	        case 12:
	            System.out.println("December");
	            break;

	        default:
	            System.out.println("Invalid month number!");
	    }
	}

}
