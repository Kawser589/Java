import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JFrame;
import javax.swing.JButton;

public class LaunchPage implements ActionListener {
	
	JFrame frame = new JFrame();
	JButton button = new JButton();
	
	public LaunchPage(){
		
		button.setBounds(100, 100, 150, 50);
		button.setText("Kawser");
		button.setFocusable(false);
		button.addActionListener(this);
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//frame.setSize(420, 420);
		frame.setLayout(null);
		frame.add(button);
		frame.setBounds(300, 250, 450, 450);
		frame.setVisible(true);
		
	}
	
	@Override
	public void actionPerformed(ActionEvent e){
		
		if (e.getSource() == button){
			frame.dispose();
			NewWindow window = new NewWindow();
		}
			
	}
}