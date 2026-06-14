import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Font;
import javax.swing.border.Border;
import javax.swing.BorderFactory;



public class Main{
	public static void main(String [] args){
		
		
		
		ImageIcon icon = new ImageIcon("Kawser.jpg");
		ImageIcon logo = new ImageIcon("logo.jpg");
		Border border = BorderFactory.createLineBorder(Color.red, 5);
		JLabel label = new JLabel();
		label.setText("Do you know How to create a Label?");
		label.setIcon(icon);
		label.setHorizontalTextPosition(JLabel.CENTER);
		label.setVerticalTextPosition(JLabel.CENTER);
		label.setForeground(Color.red);
		label.setFont(new Font("MV Boli", Font.ITALIC, 20));
		label.setIconTextGap(25);
		label.setBackground(Color.green);
		label.setOpaque(true);
		label.setBorder(border);
		label.setVerticalAlignment(JLabel.CENTER);
		label.setHorizontalAlignment(JLabel.CENTER); 
		//label.setBounds(100, 0, 750, 750);
		
		
		JFrame frame = new JFrame ();
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//frame.setSize(1000, 900);
		//frame.setLayout(null);
		frame.setResizable(true);
		frame.add(label);
		frame.setIconImage(logo.getImage());
		//frame.getContentPane().setBackground(Color.green);
		frame.setVisible(true);
		frame.pack();

	}
}