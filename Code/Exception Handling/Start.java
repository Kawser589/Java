import java.lang.*;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Start{
	public static void main(String args[]){
		
		Scanner sc = new Scanner(System.in);
		int numbers[] = new int[5];
		try{
			numbers[4] = Integer.parseInt(sc.next());
			numbers[5] = sc.nextInt();
			int result = numbers[0]/numbers[1];
			System.out.println("Result: "+result);
		}
		catch(ArithmeticException e){
			System.out.println("Divide By Zero is Undefined!"+e.getMessage());
		}
		catch(InputMismatchException e){
			System.out.println("Invalid Input");
		}
		catch(Exception e){
			System.out.println("Unknown Error"+e.getMessage());
		}
		
		System.out.println("Program Ended");
		
	}
}