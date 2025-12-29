package JavaPractice;

import java.util.Scanner;

public class IfElse {
	
	public static void DigitToWord() {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter any digit");
		int digit=sc.nextInt();
		
		if(digit==0)
			System.out.println("Entered digit is Zero");
		
		else if(digit==1)
			System.out.println("Entered digit is One");
		
		else if(digit==2)
			System.out.println("Entered digit is Two");
		
		else if(digit==3)
			System.out.println("Entered digit is Three");
		
		else if(digit==4)
			System.out.println("Entered digit is Four");
		
		else if(digit==5)
			System.out.println("Entered digit is Five");
		
		else if(digit==6)
			System.out.println("Entered digit is Six");
		
		else if(digit==7)
			System.out.println("Entered digit is Seven");
		
		else if(digit==8)
			System.out.println("Entered digit is Eight");
		
		else if(digit==9)
			System.out.println("Entered digit is Nine");
		
		else 
			System.out.println("Entered digit is Invalid Single Digit");
		
	}

}
