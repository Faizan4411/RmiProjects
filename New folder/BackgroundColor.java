import java.awt.*;
import java.awt.event.*;

class BackgroundColor implements ActionListener{
	public static void main(String arg[]){
		Frame frame=new Frame();
		
		frame.setLayout(null);
		frame.setBounds(300,200,400,400);
		
		Button buttonOne=new Button("RED");
		buttonOne.setBounds(100,50,200,50);
		buttonOne.addActionListener(this);
		
		Button buttonTwo=new Button("GREEN");
		buttonTwo.setBounds(100,120,200,50);
		buttonTwo.addActionListener(this);
		
		Button buttonThree=new Button("YELLOW");
		buttonThree.setBounds(100,190,200,50);
		buttonThree.addActionListener(this);
		
		
		
		frame.add(buttonOne);
		frame.add(buttonTwo);
		frame.add(buttonThree);
		frame.show();
		
	}
}