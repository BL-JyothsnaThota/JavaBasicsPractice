package JavaPractice;
import java.util.Scanner;
public class Quadratic {

	public static void quadraticRoots() {
	    Scanner sc = new Scanner(System.in);

	    System.out.println("Enter a:");
	    double a = sc.nextDouble();

	    System.out.println("Enter b:");
	    double b = sc.nextDouble();

	    System.out.println("Enter c:");
	    double c = sc.nextDouble();

	    double delta = b*b - 4*a*c;

	    if (delta < 0) {
	        System.out.println("No real roots.");
	        return;
	    }

	    double root1 = (-b + Math.sqrt(delta)) / (2*a);
	    double root2 = (-b - Math.sqrt(delta)) / (2*a);

	    System.out.println("Root 1: " + root1);
	    System.out.println("Root 2: " + root2);
	}

}
