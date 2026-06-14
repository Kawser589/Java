import javax.swing.JFrame;
import javax.swing.ImageIcon;
import java.awt.Color;

public class Main{
	public static void main(String [] args){
		
		JFrame frame = new JFrame();
		frame.setTitle("It's a demo for first time");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		//frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		frame.setResizable(false);
		frame.setSize(420, 420);
		
		frame.setVisible(true);
		
		ImageIcon image = new ImageIcon("logo.jpg");
		frame.setIconImage(image.getImage());
		//frame.getContentPane().setBackground(Color.green); 
		//frame.getContentPane().setBackground(new Color(0xADCEEA)); 
		frame.getContentPane().setBackground(new Color(121, 23, 50)); 
		
	}
}
		