package JavaPractice;

import java.util.Scanner;

public class WhileLoop {
	
	public static void NaturalSum() {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter number");
		int num=sc.nextInt();
		
		int temp=0;
		int sum=0;
		
		while(temp<=num) {
			sum=sum+temp;
			temp++;
		}
		
		System.out.println("Sum of" +num+" natural numbers is:"+sum);
	}
	
	public static void Reverse() {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter number");
		int num=sc.nextInt();
		
		int temp=num;
		int reverse=0;
		while(temp!=0) {
			int r=temp%10;
			temp=temp/10;
			reverse=reverse*10 + r;
		}
		
		System.out.println("Reverse of number is"+reverse);
	}

}
