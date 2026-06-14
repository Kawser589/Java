import java.util.Scanner;

public class Kawser {
	public static void main (String [] args) {
		double x;
		double y;
		double z;
		
		Scanner scanner = new Scanner (System.in);
		
		System.out.print("Enter the base x: ");
		x = scanner.nextDouble();
		System.out.print("Enter the height y: ");
		y = scanner.nextDouble();
		
		z = Math.sqrt((x*x) + (y*y));
		
		System.out.println ("The hypotenuse z = " + z);
		scanner.close();
	}
}