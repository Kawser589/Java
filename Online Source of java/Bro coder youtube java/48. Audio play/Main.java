import java.io.*;
import java.util.Scanner;
import javax.sound.sampled.*;

public class Main{
	public static void main(String [] args) throws UnsupportedAudioFileException, IOException, LineUnavailableException{
		
		Scanner sc = new Scanner(System.in);

		File file = new File("new-edm-music-beet-mr-sandeep-rock-141616.wav");
		AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
		Clip clip = AudioSystem.getClip();
		clip.open(audioStream);
		
		String response = "";
		
		while (!response.equals("Q")){
			
			System.out.println("P = Play, S = Stop, R = reset, Q = Quit");
			System.out.print("Enter your Choice: ");
		
			response = sc.next();
			response = response.toUpperCase();
			
			switch(response){
				case("P"): clip.start();
				break;
				case("S"): clip.stop();
				break;
				case("R"): clip.setMicrosecondPosition(0);
				break;
				case("Q"): clip.close();
				break;
				default: System.out.println("Not a valid Response");
			}
					
		}
		System.out.println("Byeeeeeeee!");
		
	}
}
	