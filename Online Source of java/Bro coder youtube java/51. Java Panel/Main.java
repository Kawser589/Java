import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import java.awt.Color;
import java.awt.BorderLayout;

public class Main{
	
	public static void main(String [] args){
		
		ImageIcon icon = new ImageIcon("795_home.jpg");
		
		JLabel label = new JLabel();
		label.setText("Tanvir Ahmmed Kawser");
		label.setIcon(icon);
		label.setVerticalAlignment(JLabel.CENTER);
		label.setHorizontalAlignment(JLabel.CENTER);
		//label.setBounds(x, y, width, height);
		JPanel redPanel = new JPanel();
		redPanel.setBackground(Color.red);
		redPanel.setBounds(0, 0, 250, 250);
		
		JPanel bluePanel = new JPanel();
		bluePanel.setBackground(Color.blue);
		bluePanel.setBounds(250, 0, 150, 250);
		
		JPanel greenPanel = new JPanel();
		greenPanel.setBackground(Color.green);
		greenPanel.setBounds(0, 250, 400, 100);
		greenPanel.setLayout(new BorderLayout());
		//greenPanel.setLayout(null);
		
		JFrame frame = new JFrame();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLayout(null);
		frame.setSize(800, 800);
		frame.add(redPanel);
		frame.add(bluePanel);
		greenPanel.add(label);
		frame.add(greenPanel);
		frame.setVisible(true);
		
	}
}