package calculatrice;
import java.awt.*;
import javax.swing.*;

public class MaCalculatrice {
	public MaCalculatrice() {

		JFrame frame = new JFrame("calculatrice");
		frame.setLayout(new GridLayout(8,1));
		frame.add(new JLabel ("standar"));
	    frame.add(new JTextField() );
	    JPanel panel1 = new JPanel();
	    
		panel1.add(new JButton ("1"));
		panel1.add(new JButton ("C"));
		panel1.add(new JButton ("c"));
		panel1.add(new JButton ("E"));
		
		frame.add(panel1);
		

JPanel panel3 = new JPanel();

		panel3.add(new JButton ("2"));
		panel3.add(new JButton ("3"));
		panel3.add(new JButton ("4"));
		panel3.add(new JButton ("/"));
		
		frame.add(panel3);
		
JPanel panel4 = new JPanel();
	    
		panel4.add(new JButton ("9"));
		panel4.add(new JButton ("8"));
		panel4.add(new JButton ("7"));
		
		panel4.add(new JButton ("x"));
		
		frame.add(panel4);
		
JPanel panel5 = new JPanel();
	    
		panel5.add(new JButton ("4"));
		panel5.add(new JButton ("5"));
		panel5.add(new JButton ("6"));
		panel5.add(new JButton ("-"));
		frame.add(panel5);
		
JPanel panel6 = new JPanel();
	    
		panel6.add(new JButton ("1"));
		panel6.add(new JButton ("2"));
		panel6.add(new JButton ("3"));
		panel6.add(new JButton ("+"));
		
		frame.add(panel6);
		
JPanel panel7 = new JPanel();
	    
		panel7.add(new JButton ("p"));
		panel7.add(new JButton ("0"));
		panel7.add(new JButton (","));
		panel7.add(new JButton ("="));
		
		frame.add(panel7);
		
				frame.setSize(205,330);
		        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		        frame.setVisible(true);
	}
		
	public static void main(String[] args) {
new MaCalculatrice();
	}

}
