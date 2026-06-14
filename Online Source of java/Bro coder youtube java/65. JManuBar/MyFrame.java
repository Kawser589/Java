import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MyFrame implements ActionListener{
	
	JFrame frame = new JFrame("Manu bar");
	
	public MyFrame(){
				
		frame.setLayout(new FlowLayout());
		frame.setSize(420, 420);
		frame.setLocation(500, 200);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JMenuBar menuBar = new JMenuBar();
		JMenu fileMenu = new JMenu("File");
		JMenu editMenu = new JMenu("Edit");
		JMenu helpMenu = new JMenu("Help");
		
		JMenuItem loadItem = new JMenuItem("Load");
		JMenuItem saveItem = new JMenuItem("Save");
		JMenuItem exitItem = new JMenuItem("Exit");
		
		fileMenu.add(loadItem);
		fileMenu.add(saveItem);
		fileMenu.add(exitItem);
		
		menuBar.add(fileMenu);
		menuBar.add(editMenu);
		menuBar.add(helpMenu);
		
		
		frame.setJMenuBar(menuBar);
		
		frame.setVisible(true);
		
	}
	@Override
	public void actionPerformed(ActionEvent e){
		
						
	}
	
}