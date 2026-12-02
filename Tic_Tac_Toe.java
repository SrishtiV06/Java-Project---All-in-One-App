package test1;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.GridLayout;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.DropMode;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Tic_Tac_Toe extends JFrame {

	private JPanel contentPane;
	private JTextField X_Count;
	private JTextField O_Count;
	private int XCount1=0;
	private int OCount2=0;
	private String startGame="X";
	private int b1=10;  
	private int b2=10;
	private int b3=10;
	private int b4=10;
	private int b5=10;
	private int b6=10;
	private int b7=10;
	private int b8=10;
	private int b9=10;
	private int i=0;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tic_Tac_Toe frame = new Tic_Tac_Toe();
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
	
	
	private void WinningGame()
	{
		//For Player X Winning possibilties
		if(b1==1 && b2==1 && b3==1)
		{
			JOptionPane.showMessageDialog(contentPane, "Player X Wins", "Tic Tac Toe", JOptionPane.INFORMATION_MESSAGE);
			XCount1 ++;
			X_Count.setText(String.valueOf(XCount1));
		}
		else if(b4==1 && b5==1 && b6==1)
		{
			JOptionPane.showMessageDialog(contentPane, "Player X Wins", "Tic Tac Toe", JOptionPane.INFORMATION_MESSAGE);
			XCount1 ++;
			X_Count.setText(String.valueOf(XCount1));
		}
		else if(b7==1 && b8==1 && b9==1)
		{
			JOptionPane.showMessageDialog(contentPane, "Player X Wins", "Tic Tac Toe", JOptionPane.INFORMATION_MESSAGE);
			XCount1 ++;
			X_Count.setText(String.valueOf(XCount1));
		}
		else if(b1==1 && b4==1 && b7==1)
		{
			JOptionPane.showMessageDialog(contentPane, "Player X Wins", "Tic Tac Toe", JOptionPane.INFORMATION_MESSAGE);
			XCount1 ++;
			X_Count.setText(String.valueOf(XCount1));
		}
		else if(b2==1 && b5==1 && b8==1)
		{
			JOptionPane.showMessageDialog(contentPane, "Player X Wins", "Tic Tac Toe", JOptionPane.INFORMATION_MESSAGE);
			XCount1 ++;
			X_Count.setText(String.valueOf(XCount1));
		}
		else if(b3==1 && b6==1 && b9==1)
		{
			JOptionPane.showMessageDialog(contentPane, "Player X Wins", "Tic Tac Toe", JOptionPane.INFORMATION_MESSAGE);
			XCount1 ++;
			X_Count.setText(String.valueOf(XCount1));
		}
		else if(b1==1 && b5==1 && b9==1)
		{
			JOptionPane.showMessageDialog(contentPane, "Player X Wins", "Tic Tac Toe", JOptionPane.INFORMATION_MESSAGE);
			XCount1 ++;
			X_Count.setText(String.valueOf(XCount1));
		}
		else if(b3==1 && b5==1 && b7==1)
		{
			JOptionPane.showMessageDialog(contentPane, "Player X Wins", "Tic Tac Toe", JOptionPane.INFORMATION_MESSAGE);
			XCount1 ++;
			X_Count.setText(String.valueOf(XCount1));
		}
		
		//For Player O Winning possibilties 
		//else if is used just to check the last button is 9 without winning
				if(b1==0 && b2==0 && b3==0)
				{
					JOptionPane.showMessageDialog(contentPane, "Player O Wins", "Tic Tac Toe", JOptionPane.INFORMATION_MESSAGE);
					OCount2 ++;
					O_Count.setText(String.valueOf(OCount2));
				}
				else if(b4==0 && b5==0 && b6==0)
				{
					JOptionPane.showMessageDialog(contentPane, "Player O Wins", "Tic Tac Toe", JOptionPane.INFORMATION_MESSAGE);
					OCount2 ++;
					O_Count.setText(String.valueOf(OCount2));
				}
				else if(b7==0 && b8==0 && b9==0)
				{
					JOptionPane.showMessageDialog(contentPane, "Player O Wins", "Tic Tac Toe", JOptionPane.INFORMATION_MESSAGE);
					OCount2 ++;
					O_Count.setText(String.valueOf(OCount2));
				}
				else if(b1==0 && b4==0 && b7==0)
				{
					JOptionPane.showMessageDialog(contentPane, "Player O Wins", "Tic Tac Toe", JOptionPane.INFORMATION_MESSAGE);
					OCount2 ++;
					O_Count.setText(String.valueOf(OCount2));
				}
				else if(b2==0 && b5==0 && b8==0)
				{
					JOptionPane.showMessageDialog(contentPane, "Player O Wins", "Tic Tac Toe", JOptionPane.INFORMATION_MESSAGE);
					OCount2 ++;
					O_Count.setText(String.valueOf(OCount2));
				}
				else if(b3==0 && b6==0 && b9==0)
				{
					JOptionPane.showMessageDialog(contentPane, "Player O Wins", "Tic Tac Toe", JOptionPane.INFORMATION_MESSAGE);
					OCount2 ++;
					O_Count.setText(String.valueOf(OCount2));
				}
				else if(b1==0 && b5==0 && b9==0)
				{
					JOptionPane.showMessageDialog(contentPane, "Player O Wins", "Tic Tac Toe", JOptionPane.INFORMATION_MESSAGE);
					OCount2 ++;
					O_Count.setText(String.valueOf(OCount2));
				}
				else if(b3==0 && b5==0 && b7==0)
				{
					JOptionPane.showMessageDialog(contentPane, "Player O Wins", "Tic Tac Toe", JOptionPane.INFORMATION_MESSAGE);
					OCount2 ++;
					O_Count.setText(String.valueOf(OCount2));
				}
				// for "tie" no player wins
				else if(i==9)
				{
					JOptionPane.showMessageDialog(contentPane, "No Player Wins", "Tic Tac Toe", JOptionPane.INFORMATION_MESSAGE);
					
				}
				
		
	}
	private void choosePlayer() {
		// if at start X is pressed next will be O n vice versa
		
		if(startGame.equalsIgnoreCase("X"))    
		{
			startGame="O";
		}
		else 
		{
			startGame="X";
	
		}
	}
	
	
	
	public Tic_Tac_Toe() {
		setTitle("Tic Tac Toe");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 890, 609);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		setLocationRelativeTo(null);
		setResizable(false);
		
		JPanel panel = new JPanel();
		panel.setBorder(new LineBorder(new Color(0, 0, 139), 2));
		contentPane.add(panel, BorderLayout.CENTER);
		panel.setLayout(new GridLayout(3, 5, 2, 2));
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new LineBorder(new Color(0, 0, 139), 2, true));
		panel.add(panel_1);
		panel_1.setLayout(new BorderLayout(0, 0));
		
		JButton btn_1 = new JButton("");
		btn_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				// changing alternate colors respectively
				btn_1.setText(startGame);
				if(startGame.equalsIgnoreCase("X"))
				{
					btn_1.setForeground(Color.RED);
					b1=1;  //for winner calculation
					i++;   // for "tie" no player wins
				}
				else
				{
					btn_1.setForeground(Color.BLUE);
					b1=0;    //for winner calculation
					i++;
				}
				//function call to select either X or O
				choosePlayer();
				WinningGame();
			}
		});
		btn_1.setFont(new Font("MV Boli", Font.BOLD, 99));
		panel_1.add(btn_1, BorderLayout.CENTER);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBorder(new LineBorder(new Color(0, 0, 139), 2, true));
		panel.add(panel_2);
		panel_2.setLayout(new BorderLayout(0, 0));
		
		JButton btn_2 = new JButton("");
		btn_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				// changing alternate colors respectively
				btn_2.setText(startGame);
				if(startGame.equalsIgnoreCase("X"))
				{
					btn_2.setForeground(Color.RED);
					b2=1;
					i++;
				}
				else
				{
					btn_2.setForeground(Color.BLUE);
					b2=0;
					i++;
				}
				//function call to select either X or O
				choosePlayer();
				WinningGame();
			}
		});
		btn_2.setFont(new Font("MV Boli", Font.BOLD, 99));
		panel_2.add(btn_2, BorderLayout.CENTER);
		
		JPanel panel_3 = new JPanel();
		panel_3.setBorder(new LineBorder(new Color(0, 0, 139), 2, true));
		panel.add(panel_3);
		panel_3.setLayout(new BorderLayout(0, 0));
		
		JButton btn_3 = new JButton("");
		btn_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				// changing alternate colors respectively
				btn_3.setText(startGame);
				if(startGame.equalsIgnoreCase("X"))
				{
					btn_3.setForeground(Color.RED);
					b3=1;
					i++;
				}
				else
				{
					btn_3.setForeground(Color.BLUE);
					b3=0;
					i++;
				}
				//function call to select either X or O
				choosePlayer();
				WinningGame();
			}
		});
		btn_3.setFont(new Font("MV Boli", Font.BOLD, 99));
		panel_3.add(btn_3, BorderLayout.CENTER);
		
		JPanel panel_4 = new JPanel();
		panel_4.setBorder(new LineBorder(new Color(0, 0, 139), 2, true));
		panel.add(panel_4);
		panel_4.setLayout(new BorderLayout(0, 0));
		
		JLabel PlayerX = new JLabel("Player X");
		PlayerX.setFont(new Font("MV Boli", Font.BOLD, 35));
		panel_4.add(PlayerX, BorderLayout.CENTER);
		
		JPanel panel_5 = new JPanel();
		panel_5.setBorder(new LineBorder(new Color(0, 0, 139), 2, true));
		panel.add(panel_5);
		panel_5.setLayout(new BorderLayout(0, 0));
		
		X_Count = new JTextField();
		X_Count.setHorizontalAlignment(SwingConstants.CENTER);
		X_Count.setFont(new Font("Tahoma", Font.BOLD, 40));
		X_Count.setText("0");
		panel_5.add(X_Count, BorderLayout.CENTER);
		X_Count.setColumns(10);
		
		JPanel panel_6 = new JPanel();
		panel_6.setBorder(new LineBorder(new Color(0, 0, 139), 2, true));
		panel.add(panel_6);
		panel_6.setLayout(new BorderLayout(0, 0));
		
		JButton btn_4 = new JButton("");
		btn_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				// changing alternate colors respectively
				btn_4.setText(startGame);
				if(startGame.equalsIgnoreCase("X"))
				{
					btn_4.setForeground(Color.RED);
					b4=1;
					i++;
				}
				else
				{
					btn_4.setForeground(Color.BLUE);
					b4=0;
					i++;
				}
				//function call to select either X or O
				choosePlayer();
				WinningGame();
			}
		});
		btn_4.setFont(new Font("MV Boli", Font.BOLD, 99));
		panel_6.add(btn_4, BorderLayout.CENTER);
		
		JPanel panel_7 = new JPanel();
		panel_7.setBorder(new LineBorder(new Color(0, 0, 139), 2, true));
		panel.add(panel_7);
		panel_7.setLayout(new BorderLayout(0, 0));
		
		JButton btn_5 = new JButton("");
		btn_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				// changing alternate colors respectively
				btn_5.setText(startGame);
				if(startGame.equalsIgnoreCase("X"))
				{
					btn_5.setForeground(Color.RED);
					b5=1;
					i++;
				}
				else
				{
					btn_5.setForeground(Color.BLUE);
					b5=0;
					i++;
				}
				//function call to select either X or O
				choosePlayer();
				WinningGame();
			}
		});
		btn_5.setFont(new Font("MV Boli", Font.BOLD, 99));
		panel_7.add(btn_5, BorderLayout.CENTER);
		
		JPanel panel_8 = new JPanel();
		panel_8.setBorder(new LineBorder(new Color(0, 0, 139), 2, true));
		panel.add(panel_8);
		panel_8.setLayout(new BorderLayout(0, 0));
		
		JButton btn_6 = new JButton("");
		btn_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// changing alternate colors respectively
				btn_6.setText(startGame);
				if(startGame.equalsIgnoreCase("X"))
				{
					btn_6.setForeground(Color.RED);
					b6=1;
					i++;
				}
				else
				{
					btn_6.setForeground(Color.BLUE);
					b6=0;
					i++;
				}
				//function call to select either X or O
				choosePlayer();
				WinningGame();
			}
		});
		btn_6.setFont(new Font("MV Boli", Font.BOLD, 99));
		panel_8.add(btn_6, BorderLayout.CENTER);
		
		JPanel panel_9 = new JPanel();
		panel_9.setBorder(new LineBorder(new Color(0, 0, 139), 2, true));
		panel.add(panel_9);
		panel_9.setLayout(new BorderLayout(0, 0));
		
		JLabel PlayerO = new JLabel("Player O");
		PlayerO.setFont(new Font("MV Boli", Font.BOLD, 35));
		panel_9.add(PlayerO, BorderLayout.CENTER);
		
		JPanel panel_10 = new JPanel();
		panel_10.setBorder(new LineBorder(new Color(0, 0, 139), 2, true));
		panel.add(panel_10);
		panel_10.setLayout(new BorderLayout(0, 0));
		
		O_Count = new JTextField();
		O_Count.setEnabled(true);
		O_Count.setEditable(true);
		O_Count.setDropMode(DropMode.USE_SELECTION);
		O_Count.setBackground(new Color(255, 255, 255));
		O_Count.setForeground(new Color(0, 0, 0));
		O_Count.setHorizontalAlignment(SwingConstants.CENTER);
		O_Count.setFont(new Font("Tahoma", Font.BOLD, 40));
		O_Count.setText("0");
		panel_10.add(O_Count, BorderLayout.CENTER);
		O_Count.setColumns(10);
		
		JPanel panel_11 = new JPanel();
		panel_11.setBorder(new LineBorder(new Color(0, 0, 139), 2, true));
		panel.add(panel_11);
		panel_11.setLayout(new BorderLayout(0, 0));
		
		JButton btn_7 = new JButton("");
		btn_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				// changing alternate colors respectively
				btn_7.setText(startGame);
				if(startGame.equalsIgnoreCase("X"))
				{
					btn_7.setForeground(Color.RED);
					b7=1;
					i++;
				}
				else
				{
					btn_7.setForeground(Color.BLUE);
					b7=0;
					i++;
				}
				//function call to select either X or O
				choosePlayer();
				WinningGame();
			}
		});
		btn_7.setFont(new Font("MV Boli", Font.BOLD, 99));
		panel_11.add(btn_7, BorderLayout.CENTER);
		
		JPanel panel_12 = new JPanel();
		panel_12.setBorder(new LineBorder(new Color(0, 0, 139), 2, true));
		panel.add(panel_12);
		panel_12.setLayout(new BorderLayout(0, 0));
		
		JButton btn_8 = new JButton("");
		btn_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				// changing alternate colors respectively
				btn_8.setText(startGame);
				if(startGame.equalsIgnoreCase("X"))
				{
					btn_8.setForeground(Color.RED);
					b8=1;
					i++;
				}
				else
				{
					btn_8.setForeground(Color.BLUE);
					b8=0;
					i++;
				}
				//function call to select either X or O
				choosePlayer();
				WinningGame();
			}
		});
		btn_8.setFont(new Font("MV Boli", Font.BOLD, 99));
		panel_12.add(btn_8, BorderLayout.CENTER);
		
		JPanel panel_13 = new JPanel();
		panel_13.setBorder(new LineBorder(new Color(0, 0, 139), 2, true));
		panel.add(panel_13);
		panel_13.setLayout(new BorderLayout(0, 0));
		
		JButton btn_9 = new JButton("");
		btn_9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				// changing alternate colors respectively
				btn_9.setText(startGame);
				if(startGame.equalsIgnoreCase("X"))
				{
					btn_9.setForeground(Color.RED);
					b9=1;
					i++;
				}
				else
				{
					btn_9.setForeground(Color.BLUE);
					b9=0;
					i++;
				}
				//function call to select either X or O and calculate the score
				choosePlayer();
				WinningGame();
			}
		});
		btn_9.setFont(new Font("MV Boli", Font.BOLD, 99));
		panel_13.add(btn_9, BorderLayout.CENTER);
		
		JPanel panel_14 = new JPanel();
		panel_14.setBorder(new LineBorder(new Color(0, 0, 139), 2, true));
		panel.add(panel_14);
		panel_14.setLayout(new BorderLayout(0, 0));
		
		JButton btn_Reset = new JButton("Reset");
		btn_Reset.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				btn_1.setText(null);
				btn_2.setText(null);
				btn_3.setText(null);
				btn_4.setText(null);
				btn_5.setText(null);
				btn_6.setText(null);
				btn_7.setText(null);
				btn_8.setText(null);
				btn_9.setText(null);
				//resetting value also, for proper calculation
				b1=10;
				b2=10;
				b3=10;
				b4=10;
				b5=10;
				b6=10;
				b7=10;
				b8=10;
				b9=10;
				i=0;
			}
		});
		btn_Reset.setFont(new Font("Verdana", Font.PLAIN, 30));
		panel_14.add(btn_Reset, BorderLayout.CENTER);
		
		JPanel panel_15 = new JPanel();
		panel_15.setBorder(new LineBorder(new Color(0, 0, 139), 2, true));
		panel.add(panel_15);
		panel_15.setLayout(new BorderLayout(0, 0));
		
		JButton btn_Exit = new JButton("Exit");
		btn_Exit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				AppHome home=new AppHome();
				home.setVisible(true);
				dispose();
			}
		});
		btn_Exit.setFont(new Font("Verdana", Font.PLAIN, 30));
		panel_15.add(btn_Exit, BorderLayout.CENTER);
	}

}
