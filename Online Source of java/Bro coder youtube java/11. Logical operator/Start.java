import java.util.Scanner;

public class Start{
	public static void main (String [] args){
		/* 
			&& = and
			|| = or
			! = not 
		*/
		Scanner sc = new Scanner (System.in);
		
		float a;
		System.out.print ("Enter your CGPA: ");
		a = sc.nextFloat();
		if ( a < 4 && a >= 3.5){
			System.out.println ("You got \'A+\'");
		}
		else if ( a < 3.5 && a >= 3){
			System.out.println("You got \"A\"");
		}
		else if ( a < 3 && a >= 2.5) {
			System.out.println ("You got \"B+\"");
		}
		else if ( a < 2.5 && a >= 2) {
			System.out.println("You got \"B\"");
		}
		else if ( a < 2 && a >= 1) {
			System.out.println ( "Tou are a probation student");
		}
		else if ( a < 1 && a >= 0 ) {
			System.out.println("You are Failed");
		}
		else {
			System.out.println("CGPA must be under 4.00");
		}
		
	}
}
		
		 