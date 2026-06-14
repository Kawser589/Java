import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Frame implements ActionListener{
	
	JFrame frame;
	JTextField textField;
	JButton button;
	
	public Frame(){
		
		button = new JButton("Submit");
		button.setBounds(60, 100, 90, 40);
		button.setBackground(Color.blue);
		button.setForeground(Color.white);
		button.setFocusable(false);
		button.addActionListener(this);
		
		textField = new JTextField();
		textField.setForeground(Color.red);
		textField.setBounds(30, 30, 250, 40);
		//textField.setPreferredSize(new Dimension(250, 40));
		textField.setBackground(Color.black);
		textField.setFont(new Font("Consolas", Font.PLAIN, 35)); 
		textField.setCaretColor(Color.yellow);
		textField.setText("Kawser");
			
		frame = new JFrame();
		frame.setSize(420, 420);
		frame.setLocation(600, 200);
		frame.setLayout(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		frame.add(textField);
		frame.add(button);
		frame.getContentPane().setBackground(Color.green);
		
	}
	@Override
	public void actionPerformed(ActionEvent e){
		
		if(e.getSource() == button){
			System.out.println("Hello " + textField.getText());
		}
		
	}
	
}