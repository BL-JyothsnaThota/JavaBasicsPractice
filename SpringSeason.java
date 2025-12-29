package JavaPractice;
import java.util.Scanner;
public class SpringSeason {

	public static void springSeason() {
	    Scanner sc = new Scanner(System.in);

	    System.out.println("Enter month (m):");
	    int m = sc.nextInt();

	    System.out.println("Enter day (d):");
	    int d = sc.nextInt();

	    boolean isSpring = (m == 3 && d >= 20) ||
	                       (m == 4) ||
	                       (m == 5) ||
	                       (m == 6 && d <= 20);

	    System.out.println("Spring Season? " + isSpring);
	}

}
