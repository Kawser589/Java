import java.util.Random;

public class RandomNumber{
	public static void main (String [] args){
		Random random = new Random();
		int x = random.nextInt(6) + 1;
		System.out.println("Integer random: " +x);
		
		double y = random.nextDouble(10) + 1;
		System.out.println("Double random: " +y);
		
		boolean z = random.nextBoolean();
		System.out.println ("Boolean random: " +z);
	}
}