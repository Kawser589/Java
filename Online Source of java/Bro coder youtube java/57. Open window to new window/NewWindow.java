import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Color;

public class NewWindow{
	
	JFrame frame = new JFrame();
	JLabel label = new JLabel();
	
	public NewWindow(){
		
		label.setSize(250, 250);
		label.setText("I LoVe You");
		
		
		frame.setBounds(300, 250, 450, 450);
		frame.add(label);
		frame.setLayout(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}
	
	
}
