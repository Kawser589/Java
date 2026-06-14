import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.*;
import java.awt.event.*;

public class MyFrame extends JFrame implements ActionListener{
	JCheckBox checkBox;
	JButton button;
	
	public MyFrame(){
		
		super("Checkbox");
		this.setSize(420, 420);
		//this.setLayout(new FlowLayout());
		this.setLayout(null);
		//this.pack();
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocation(500, 250);
		
		button = new JButton("Submit");
		button.setBounds(150, 150, 120, 30);
		button.setFocusable(false);
		button.setBackground(Color.red);
		button.setForeground(Color.green);
		button.setFont(new Font("Consolus", Font.PLAIN, 25));
		button.addActionListener(this);
		
		checkBox = new JCheckBox("I'm not a robot");
		checkBox.setForeground(Color.green);
		checkBox.setBackground(Color.red);
		checkBox.setFont(new Font("Consolus", Font.PLAIN, 25));
		checkBox.setBounds(100, 100, 200, 40);
		checkBox.setFocusable(false);
		
		this.add(button);
		this.add(checkBox);
		this.setVisible(true);
		
	}
	@Override
	public void actionPerformed(ActionEvent e){
		if (e.getSource() == button){
			System.out.println(checkBox.isSelected());
		}
	}
	
}