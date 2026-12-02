package test1;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AppHome extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AppHome frame = new AppHome();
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
	public AppHome() {
		setTitle("All In One App");
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 639, 599);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 128));
		contentPane.setBorder(new LineBorder(new Color(0, 0, 128), 4, true));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		this.setLocationRelativeTo(null);
		setResizable(false);
		
		JButton btnNotepad = new JButton("");
		btnNotepad.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 Notepad obj1 = new Notepad();
					obj1.setVisible(true);  //to call Frame
					dispose();
			}
		});
		btnNotepad.setIcon(new ImageIcon("C:\\Users\\Shrishti Vishwakarma\\Desktop\\Eclipse\\Project imgs\\notepad.png"));
		btnNotepad.setForeground(Color.BLACK);
		btnNotepad.setFont(new Font("Snap ITC", Font.PLAIN, 20));
		btnNotepad.setBackground(new Color(0, 191, 255));
		btnNotepad.setBounds(36, 88, 131, 137);
		contentPane.add(btnNotepad);
		
		JLabel lblNewLabel_10 = new JLabel("Home");
		lblNewLabel_10.setForeground(new Color(0, 255, 255));
		lblNewLabel_10.setFont(new Font("Engravers MT", Font.BOLD, 40));
		lblNewLabel_10.setBounds(231, 27, 161, 37);
		contentPane.add(lblNewLabel_10);
		
		JButton btnCalci = new JButton("");
		btnCalci.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				SimpleCalci obj = new SimpleCalci();
				obj.setVisible(true);     
				dispose();
			}
		});
		btnCalci.setIcon(new ImageIcon("C:\\Users\\Shrishti Vishwakarma\\Desktop\\Eclipse\\Project imgs\\calculator.png"));
		btnCalci.setBackground(Color.BLUE);
		btnCalci.setBounds(177, 88, 131, 137);
		contentPane.add(btnCalci);
		
		JButton btnScicalci = new JButton("");
		btnScicalci.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 ScientificCalci obj2 = new ScientificCalci();
					
					obj2.setVisible(true);           //   obj.main(null); -->> to call Application Window
					dispose();
			}
		});
		btnScicalci.setIcon(new ImageIcon("C:\\Users\\Shrishti Vishwakarma\\Desktop\\Eclipse\\Project imgs\\scientific-calcii edit.jpg"));
		btnScicalci.setBackground(new Color(100, 149, 237));
		btnScicalci.setBounds(318, 88, 131, 137);
		contentPane.add(btnScicalci);
		
		JButton btnWordcount = new JButton("");
		btnWordcount.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Word_Count obj3=new Word_Count();
				
				obj3.main(null);
				dispose();
			}
		});
		btnWordcount.setIcon(new ImageIcon("C:\\Users\\Shrishti Vishwakarma\\Desktop\\Eclipse\\Project imgs\\word-count-tool.png"));
		btnWordcount.setBackground(new Color(0, 191, 255));
		btnWordcount.setBounds(459, 88, 131, 137);
		contentPane.add(btnWordcount);
		
		JButton btnSnake = new JButton("");
		btnSnake.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				SnakeGame obj6=new SnakeGame();
				obj6.main(null);    //call class and application window
				dispose();
			}
		});
		btnSnake.setIcon(new ImageIcon("C:\\Users\\Shrishti Vishwakarma\\Desktop\\Eclipse\\Project imgs\\snake.png"));
		btnSnake.setBackground(Color.GREEN);
		btnSnake.setBounds(36, 235, 131, 137);
		contentPane.add(btnSnake);
		
		JButton btnTictactoe = new JButton("");
		btnTictactoe.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Tic_Tac_Toe obj5=new Tic_Tac_Toe();
				obj5.setVisible(true);
				dispose();
			}
		});
		btnTictactoe.setIcon(new ImageIcon("C:\\Users\\Shrishti Vishwakarma\\Desktop\\Eclipse\\Project imgs\\tic-tac-toe-glow.jpg"));
		btnTictactoe.setBackground(new Color(0, 0, 128));
		btnTictactoe.setBounds(177, 233, 131, 139);
		contentPane.add(btnTictactoe);
		
		JButton btnPingpong = new JButton("");
		btnPingpong.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
            
				Pong_Game obj7=new Pong_Game();
				
				obj7.main(null);
				dispose();
			}
		});
		btnPingpong.setIcon(new ImageIcon("C:\\Users\\Shrishti Vishwakarma\\Desktop\\Eclipse\\Project imgs\\ping pong.png"));
		btnPingpong.setBackground(Color.BLACK);
		btnPingpong.setBounds(318, 235, 131, 139);
		contentPane.add(btnPingpong);
		
		JButton btnNumber = new JButton("");
		btnNumber.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
              PuzzleGame obj8 = new PuzzleGame();
				
				obj8.main(null);
				dispose();
			}
		});
		btnNumber.setIcon(new ImageIcon("C:\\Users\\Shrishti Vishwakarma\\Desktop\\Eclipse\\Project imgs\\no. puzzle.jpg"));
		btnNumber.setBackground(new Color(205, 133, 63));
		btnNumber.setBounds(459, 235, 131, 137);
		contentPane.add(btnNumber);
		
		JButton btnConvert = new JButton("");
		btnConvert.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Currency_Converter obj4=new Currency_Converter();
				obj4.setVisible(true);
				dispose();
			}
		});
		btnConvert.setIcon(new ImageIcon("C:\\Users\\Shrishti Vishwakarma\\Desktop\\Eclipse\\Project imgs\\Curency Converter.png"));
		btnConvert.setBounds(177, 382, 131, 137);
		contentPane.add(btnConvert);
		
		JButton btnNewButton = new JButton("");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Login log=new Login();
				log.setVisible(true);
				dispose();
				 JOptionPane.showMessageDialog(null, "LOGOUT Successfully!");
				
			}
		});
		btnNewButton.setForeground(new Color(178, 34, 34));
		btnNewButton.setIcon(new ImageIcon("C:\\Users\\Shrishti Vishwakarma\\Desktop\\Eclipse\\Project imgs\\Logout.png"));
		btnNewButton.setFont(new Font("Myanmar Text", Font.BOLD, 25));
		btnNewButton.setBounds(317, 384, 131, 135);
		contentPane.add(btnNewButton);
	}
}
