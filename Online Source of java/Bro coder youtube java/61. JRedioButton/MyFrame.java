import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.*;
import java.awt.event.*;

public class MyFrame extends JFrame implements ActionListener{
	
	JRadioButton pizzaButton, burgerButton, cakeButton;
	ButtonGroup group;
	public MyFrame(){
		
		super("Radio Button");
		
		pizzaButton = new JRadioButton("Pizza");
		burgerButton = new JRadioButton("Burger");
		cakeButton = new JRadioButton("Cake");
		
		group = new ButtonGroup();
		group.add(pizzaButton);
		group.add(burgerButton);
		group.add(cakeButton);
		
		pizzaButton.addActionListener(this);
		burgerButton.addActionListener(this);
		cakeButton.addActionListener(this);
		
		this.setLayout(new FlowLayout());
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocation(500, 250);
		this.add(pizzaButton);
		this.add(burgerButton);
		this.add(cakeButton);
		this.pack();
		this.setVisible(true);
		
	}
	@Override
	public void actionPerformed(ActionEvent e){
		if(e.getSource() == pizzaButton){
			System.out.println("You orderd Pizza!");
		}
		if(e.getSource() == burgerButton){
			System.out.println("You orderd Burger!");
		}
		if(e.getSource() == cakeButton){
			System.out.println("You orderd Cake!");
		}
		
	}
	
}