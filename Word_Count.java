package test1;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JTextArea;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;

public class Word_Count extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Word_Count frame = new Word_Count();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Word_Count() {
		setTitle("Word Count");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 763, 591);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(188, 143, 143));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		setLocationRelativeTo(null);
		setResizable(false);
		
		JTextArea textArea = new JTextArea();
		textArea.setBackground(new Color(255, 239, 213));
		textArea.setFont(new Font("Rockwell", Font.PLAIN, 20));
		textArea.setBounds(36, 63, 664, 288);
		contentPane.add(textArea);
		
		JLabel Words_Count = new JLabel("Total Words");
		Words_Count.setHorizontalAlignment(SwingConstants.CENTER);
		Words_Count.setFont(new Font("OCR A Extended", Font.BOLD, 20));
		Words_Count.setBounds(62, 393, 148, 33);
		contentPane.add(Words_Count);
		
		JLabel Characters = new JLabel("Total Characters");
		Characters.setHorizontalAlignment(SwingConstants.CENTER);
		Characters.setFont(new Font("OCR A Extended", Font.BOLD, 20));
		Characters.setBounds(493, 393, 207, 33);
		contentPane.add(Characters);
		
		JButton Reset = new JButton("Reset");
		Reset.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textArea.setText(null);
				
			}
		});
		Reset.setFont(new Font("OCR A Extended", Font.BOLD, 30));
		Reset.setBackground(new Color(224, 255, 255));
		Reset.setBounds(36, 455, 189, 61);
		contentPane.add(Reset);
		
		JButton Count = new JButton("Count");
		Count.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String text=textArea.getText();    //store text
				String[] words=text.split("\\s");   //create string array and store text in array. whenever space will occur it will count one word 
				Words_Count.setText("Words "+words.length);   //it will show total no of words 
				Characters.setText("Characters "+text.length());  // it will show total length of words
			}
		});
		Count.setFont(new Font("OCR A Extended", Font.BOLD, 30));
		Count.setBackground(new Color(224, 255, 255));
		Count.setBounds(256, 455, 245, 61);
		contentPane.add(Count);
		
		JButton Exit = new JButton("Exit");
		Exit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AppHome home=new AppHome();
				home.setVisible(true);
				dispose();
				
			}
		});
		Exit.setFont(new Font("OCR A Extended", Font.BOLD, 30));
		Exit.setBackground(new Color(224, 255, 255));
		Exit.setBounds(529, 455, 189, 61);
		contentPane.add(Exit);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\Shrishti Vishwakarma\\Desktop\\Eclipse\\Project imgs\\WoWall.jpg"));
		lblNewLabel.setBounds(0, 0, 759, 563);
		contentPane.add(lblNewLabel);
	}
}
