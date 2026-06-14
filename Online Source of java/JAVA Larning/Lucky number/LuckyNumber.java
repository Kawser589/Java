import java.util.Scanner;
public class LuckyNumber {
	
	public static void main (String [] args){
		int n;
		//Scanner sc = ;
		System.out.print("Enter a 4 digit number: ");
		n = new Scanner (System.in).nextInt();
		if ( n > 999 && n < 10000){
			int fourthNumber = n % 10;
			int thirdNumber = (n / 10) % 10;
			int secondNumber = (n / 100) % 10;
			int firstNumber = (n / 1000) % 10;
			
			if (firstNumber + secondNumber == thirdNumber + fourthNumber){
				System.out.println("It's a lucky number");
			}
			else{
				System.out.println("It's not a lucky number");
			}
		}
		else{
			System.out.println("Enter a four digit number");
		}	
	}
}
		
		