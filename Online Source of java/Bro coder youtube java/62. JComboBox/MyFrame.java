import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.*;
import java.awt.event.*;

public class MyFrame extends JFrame implements ActionListener{
	
	JComboBox comboBox;
	
	public MyFrame(){
		super("ComboBox");
		String animals[] = {"Dog", "Cat", "Bird's", "Peacoke", "Cook", "Horse"};
		comboBox = new JComboBox(animals);
		comboBox.setSize(240, 30);
		//comboBox.setEditable(true);
		//System.out.println(comboBox.getItemCount());
		//comboBox.addItem("Heoman");
		//comboBox.insertItemAt("Duck", 1);
		//comboBox.setSelectedIndex(2);
		//comboBox.removeItem("Cat");
		//comboBox.removeItemAt(3);
		//comboBox.removeAllItems();
		comboBox.addActionListener(this);
		
				
		this.setLayout(new FlowLayout());
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocation(500, 250);
		this.add(comboBox);
		this.pack();
		this.setVisible(true);
		
	}
	@Override
	public void actionPerformed(ActionEvent e){
		if (e.getSource() == comboBox){
				System.out.println(comboBox.getSelectedItem());
				//System.out.println(comboBox.getSelectedIndex());
		}
		
		
	}
	
}