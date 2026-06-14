import javax.swing.JSlider;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;

public class MyFrame implements ChangeListener{
	
	JSlider slider;
	JPanel panel;
	JLabel label;
	JFrame frame;
	
	
	public MyFrame(){
		frame = new JFrame("Slider Demo");
		panel = new JPanel();
		label = new JLabel();
		slider = new JSlider(0, 100, 50);
		
		label.setText("Temprature = " + slider.getValue() + "°C");
		label.setFont(new Font("MV Boli", Font.PLAIN, 25));
		
		slider.setPreferredSize(new Dimension(400, 200));
		
		slider.setPaintTicks(true);
		slider.setMinorTickSpacing(10);
		
		slider.setPaintTrack(true);
		slider.setMajorTickSpacing(25);
		slider.setPaintLabels(true);
		slider.setFont(new Font("MV Boli", Font.PLAIN, 15));
		slider.setForeground(Color.red);
		//slider.setBackground(Color.blue);
		slider.setOrientation(SwingConstants.VERTICAL);
		//slider.setOrientation(SwingConstants.HORIZONTAL);
		
		slider.addChangeListener(this);
		
		panel.add(slider);
		panel.add(label);
		frame.add(panel);
		frame.setSize(420, 420);
		frame.setLocation(500, 200);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		
	}
	@Override
	public void stateChanged(ChangeEvent e){
		
		label.setText("Temprature = " + slider.getValue() + "°C");
		
				
	}
	
}