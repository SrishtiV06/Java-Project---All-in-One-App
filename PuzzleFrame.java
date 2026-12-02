package test1;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.Color;

public class PuzzleFrame extends JFrame{

	Number_Puzzle NP;
	PuzzleFrame(){
		

		 NP = new Number_Puzzle();
		 getContentPane().add(NP);
		 NP.setLayout(null);
		 this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		 this.setTitle("Number Puzzle");
		 this.setResizable(false);
		 Number_Puzzle number_Puzzle = new Number_Puzzle(4, 550, 30);
		 this.getContentPane().add(number_Puzzle, BorderLayout.CENTER);
		 number_Puzzle.setLayout(null);
		 
		 JButton btnNewButton = new JButton("Exit");
		 btnNewButton.setBackground(new Color(255, 215, 0));
		 btnNewButton.setFont(new Font("MV Boli", Font.BOLD, 20));
		 btnNewButton.addActionListener(new ActionListener() {
		 	public void actionPerformed(ActionEvent e) {
		 		AppHome home=new AppHome();
		 		home.setVisible(true);
		 		dispose();
		 	}
		 });
		 btnNewButton.setBounds(464, 539, 76, 31);
		 number_Puzzle.add(btnNewButton);
		 this.pack();
		 //center on the screen
		 this.setLocationRelativeTo(null);
		 this.setVisible(true);
	}
}
