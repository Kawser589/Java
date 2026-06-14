import javax.swing.JFrame;
import javax.swing.ImageIcon;
import java.awt.Color;

public class MyFrame extends JFrame{
	
	public MyFrame(){
		
		this.setTitle("It's a demo for first time");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//this.setDefaultCloseOperation(Jthis.HIDE_ON_CLOSE);
		//this.setDefaultCloseOperation(Jthis.DO_NOTHING_ON_CLOSE);
		this.setResizable(false);
		this.setSize(420, 420);
		
		this.setVisible(true);
		
		ImageIcon image = new ImageIcon("logo.jpg");
		this.setIconImage(image.getImage());
		//this.getContentPane().setBackground(Color.green); 
		//this.getContentPane().setBackground(new Color(0xADCEEA)); 
		this.getContentPane().setBackground(new Color(121, 23, 50)); 
		
		
	}
	
	
}