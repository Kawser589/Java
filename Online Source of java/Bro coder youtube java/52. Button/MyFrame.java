import java.awt.event.*;
import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.Font;
import javax.swing.BorderFactory;
import java.awt.Color;
import javax.swing.JLabel;



public class MyFrame extends JFrame implements ActionListener {
	
	JButton button;
	JLabel label;
	
	public MyFrame(){
		
		ImageIcon icon = new ImageIcon("D:\\2. Spring Semester 2024\\01. online Source of java\\01. bro coder youtube java\\51. Java Panel\\795_home.jpg");
		
		label = new JLabel();
		label.setIcon(icon);
		label.setBounds(200, 150, 300, 300);
		label.setVisible(false);
		
		button = new JButton();
		
		//button = new JButton("Kawser");
		
		button.setBounds(150, 150, 250, 50); 
		button.setIcon(icon);
		button.setHorizontalTextPosition(JButton.LEFT);
		button.setText("Kawser");
		button.setFocusable(false);
		button.addActionListener(this);
		//button.addActionListener( e -> System.out.println("ShortCut"));
		button.setFont(new Font("Comic Sans", Font.BOLD, 25));
		button.setForeground(Color.red);
		button.setBackground(Color.green);
		button.setBorder(BorderFactory.createEtchedBorder());
		//button.setEnabled(false);
		
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//frame.setSize(500, 500);
		this.setLayout(null);
		this.setBounds(250, 150, 500, 500);
		this.add(button);
		this.add(label);
		this.setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e){
		if (e.getSource()== button){
			System.out.println("Clicked on Kawser");
			//button.setEnabled(false); //one click and disable
			label.setVisible(true);
		}
	}
}
