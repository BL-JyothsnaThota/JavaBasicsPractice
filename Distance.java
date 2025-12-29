package JavaPractice;
import java.util.Scanner;
public class Distance {

	public static void calculateDistance() {
	    Scanner sc = new Scanner(System.in);

	    System.out.println("Enter x:");
	    int x = sc.nextInt();

	    System.out.println("Enter y:");
	    int y = sc.nextInt();

	    double distance = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));

	    System.out.println("Distance from origin = " + distance);
	}

}
