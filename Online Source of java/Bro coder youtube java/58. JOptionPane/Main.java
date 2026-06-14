import javax.swing.JOptionPane;
import javax.swing.ImageIcon;

public class Main{
	public static void main(String [] args){
		
		ImageIcon icon = new ImageIcon("1.png");
		JOptionPane.showMessageDialog(null, "This is some useless info", "info", JOptionPane.PLAIN_MESSAGE);
		JOptionPane.showMessageDialog(null, "This is more useless info", "Information", JOptionPane.INFORMATION_MESSAGE);
		JOptionPane.showMessageDialog(null, "Really ?", "Question", JOptionPane.QUESTION_MESSAGE);
		JOptionPane.showMessageDialog(null, "Your computar has a VIRUS!!!", "Warning", JOptionPane.WARNING_MESSAGE);
		JOptionPane.showMessageDialog(null, "Call tech support now!!", "Error", JOptionPane.ERROR_MESSAGE);
		
		JOptionPane.showConfirmDialog(null, "Do you even code?", "Title", JOptionPane.YES_NO_CANCEL_OPTION);
		JOptionPane.showConfirmDialog(null, "Do you even code?", "Title", JOptionPane.YES_NO_OPTION);
		JOptionPane.showInputDialog("What is your name?");
		
		String opt[] = {"Thank you", "Welcome", "Well done"};
		
		JOptionPane.showOptionDialog(null, 
		"You are awsome!", "Title", 
		JOptionPane.YES_NO_CANCEL_OPTION, 
		JOptionPane.INFORMATION_MESSAGE, 
		icon, opt, 0);
	}
}