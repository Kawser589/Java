public class Main {
	public static void main (String [] args){
		
		int age = 10;
		
		if(age >= 18 && age < 60){
			System.out.println("You are an adult");
		}
		else if (age < 18){
			System.out.println("You are a Baby");
		}
		else{
			System.out.println("You are going to die");
		}
	}
}