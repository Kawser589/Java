import java.util.Scanner;
public class WhileLoop{
	public static void main (String [] args){
		
		/*while (1==1){
			System.out.println("My name is Kawser.");
		}*/
		Scanner sc = new Scanner (System.in);
		String name = "";
		while (name.isBlank()){
			System.out.print("Enter your name: ");
			name = sc.nextLine();
		}
		System.out.println("Hello! " +name);
	}
}