package test1;

import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;

public class SnakeFrame extends JFrame{
SnakeFrame(){
SnakePanel snakePanel = new SnakePanel();
getContentPane().add(snakePanel);
JButton btnNewButton = new JButton("Exit");
btnNewButton.addActionListener(new ActionListener() {
	public void actionPerformed(ActionEvent e) {
		AppHome home=new AppHome();
		home.setVisible(true);
		dispose();
	}
});
btnNewButton.setFont(new Font("MV Boli", Font.BOLD, 15));
btnNewButton.setBounds(525, 10, 65, 32);
snakePanel.add(btnNewButton);
JButton btnNewButton_1 = new JButton("Restart");
btnNewButton_1.setFont(new Font("MV Boli", Font.BOLD, 20));
btnNewButton_1.addActionListener(new ActionListener() {
	public void actionPerformed(ActionEvent e) {
		dispose();
		SnakeGame SG=new SnakeGame();
		SG.main(null);
		
	}
});
btnNewButton_1.setBounds(249, 545, 118, 32);
snakePanel.add(btnNewButton_1);
this.setTitle("Snake");
this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
this.setResizable(false);
this.pack();
this.setVisible(true);
this.setLocationRelativeTo(null);

}
}