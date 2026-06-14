import java.io.FileWriter;
import java.io.IOException;

public class Main{
	public static void main(String [] args){
		
		try{
			
			FileWriter writer = new FileWriter("Kawser.txt");
			writer.write("Twinkel twinkel little star \nHow I wonder what you are \nUp above the world so high \nLike a diomond in the sky");
			writer.append("\n(A poem by English Book)");
			writer.close();
		}
		catch (IOException e){
			e.printStackTrace();
		}
	
	}
}
		