package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentPage extends JFrame implements ActionListener{
	Font titleFont = new Font("Cambria",Font.PLAIN,25);
	Font font20 = new Font("Cambria",Font.PLAIN,20);
	Font font15 = new Font("Cambria",Font.PLAIN,15);
	
	
	JTextField name;
	JButton submitBtn,addBtn;
	
	public StudentPage(){
		super("Student Page");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(700,600);
		this.setLocation(250,50);
		this.setLayout(null);
		
		//Welcome Title
		JLabel title = new JLabel("Welcome to Student Management Page");
		title.setBounds(100,10,500,40); //x,y,w,h
		title.setFont(titleFont);
		this.add(title);
		
		//Name Lable
		JLabel nameLabel = new JLabel("Full Name");
		nameLabel.setBounds(10,60,150,30); //x,y,w,h
		nameLabel.setFont(font20);
		this.add(nameLabel);
		
		//Name TextField
		name = new JTextField();
		name.setBounds(170,60,200,30); //x,y,w,h
		name.setFont(font20);
		this.add(name);
		
		//Button
		submitBtn = new JButton("Submit");
		submitBtn.setBounds(170,100,200,30); //x,y,w,h
		submitBtn.setFont(font20);
		submitBtn.addActionListener(this);
		this.add(submitBtn);
		
		//Button
		addBtn = new JButton("Add Button");
		addBtn.setBounds(170,140,200,30); //x,y,w,h
		addBtn.setFont(font20);
		addBtn.addActionListener(this);
		this.add(addBtn);
		
		
		
		this.setVisible(true);
	}
	
	public void actionPerformed(ActionEvent e){
		if(e.getSource() == submitBtn){
			System.out.println("Submit Clicked");
			String msg = "";
			if(!name.getText().isEmpty()){
				msg = "Hello "+name.getText();
			}
			else{
				msg = "Please Enter a Name";
			}
			JOptionPane.showMessageDialog(this,msg);
		}
		else if(e.getSource() == addBtn){
			System.out.println("Add Clicked");			
		}
	}
	
}