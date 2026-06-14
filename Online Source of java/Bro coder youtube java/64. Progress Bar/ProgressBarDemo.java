import javax.swing.*;
import java.awt.*;

public class ProgressBarDemo{
	
	JFrame frame = new JFrame();
	JProgressBar bar = new JProgressBar(0, 500);
	
	public ProgressBarDemo(){
		
		bar.setValue(0);
		bar.setBounds(10, 50, 400, 40);
		bar.setStringPainted(true);
		bar.setFont(new Font("MV Boli", Font.BOLD, 25));
		bar.setForeground(Color.red);
		bar.setBackground(Color.black);
		
		frame.add(bar);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(435, 180);
		frame.setLocation(500, 250);
		frame.setLayout(null);
		frame.setVisible(true);
		
		fill();
	}
	public void fill(){
		int counter = 0;
		
		while(counter <= 500){
			
			bar.setValue(counter);
			try {
				Thread.sleep(10);//mili second
			}
			catch (InterruptedException e){
				e.printStackTrace();
			}
		counter +=1;
		}
		bar.setString("Done!");
	}
}