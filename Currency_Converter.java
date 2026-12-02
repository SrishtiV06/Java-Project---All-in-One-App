package test1;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;

public class Currency_Converter extends JFrame {

	private JPanel contentPane;
	private JTextField textConvert;
	private JComboBox Start_Box;
	private JComboBox End_Box;
	private JLabel lbl_To;
	private JLabel lbl_Result;
	private JButton btn_Reset;
	private JButton btn_Convert;
	private JButton btn_Exit;
	private JLabel lbl_Con;
	double result=0.0;
	double input;
	
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Currency_Converter frame = new Currency_Converter();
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
	public Currency_Converter() {
		setTitle("Currency Converter");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 624, 528);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		setLocationRelativeTo(null);
		setResizable(false);
		
		JLabel lblNewLabel = new JLabel("Currency Converter");
		lblNewLabel.setFont(new Font("Perpetua Titling MT", Font.BOLD, 25));
		lblNewLabel.setBounds(135, 32, 334, 32);
		contentPane.add(lblNewLabel);
		
		JLabel lbl_Con = new JLabel("Convert from:");
		lbl_Con.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lbl_Con.setBounds(59, 108, 134, 25);
		contentPane.add(lbl_Con);
		
		JLabel lbl_To = new JLabel("Covert to:");
		lbl_To.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lbl_To.setBounds(59, 171, 134, 25);
		contentPane.add(lbl_To);
		
		textConvert = new JTextField();
		textConvert.setHorizontalAlignment(SwingConstants.CENTER);
		textConvert.setText("--,--");
		textConvert.setFont(new Font("Tahoma", Font.PLAIN, 18));
		textConvert.setBounds(187, 108, 120, 26);
		contentPane.add(textConvert);
		textConvert.setColumns(10);
		
		JComboBox Start_Box = new JComboBox();
		Start_Box.setFont(new Font("Tahoma", Font.PLAIN, 20));
		Start_Box.setModel(new DefaultComboBoxModel(new String[] {"SELECT", "INR", "USD", "EUR"}));
		Start_Box.setBounds(357, 108, 225, 27);
		contentPane.add(Start_Box);
		
		JComboBox End_Box = new JComboBox();
		End_Box.setModel(new DefaultComboBoxModel(new String[] {"SELECT", "INR", "USD", "EUR"}));
		End_Box.setFont(new Font("Tahoma", Font.PLAIN, 20));
		End_Box.setBounds(187, 171, 210, 27);
		contentPane.add(End_Box);
		
		JLabel lbl_Result = new JLabel("Result");
		lbl_Result.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_Result.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lbl_Result.setBounds(173, 247, 249, 25);
		contentPane.add(lbl_Result);
		
		JButton btn_Reset = new JButton("Reset");
		btn_Reset.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Start_Box.setSelectedIndex(0);
				End_Box.setSelectedIndex(0);
				lbl_Result.setText("0.00");
				textConvert.setText("--,--");
			}
		});
		btn_Reset.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btn_Reset.setBounds(70, 319, 128, 46);
		contentPane.add(btn_Reset);
		
		JButton btn_Convert = new JButton("Convert");
		btn_Convert.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				input = Double.parseDouble(textConvert.getText());  //convert the input string into double
				//convert all possible combos
				//convertion of 1 euro to usd. 1euro=1.17$ 
				if(Start_Box.getSelectedItem().equals("EUR") && End_Box.getSelectedItem().equals("USD"))
				{
					result = input*1.17;
					lbl_Result.setText("$ "+result);
				}
				if(Start_Box.getSelectedItem().equals("USD") && End_Box.getSelectedItem().equals("EUR"))
				{
					result = input*0.83;
					lbl_Result.setText("Eu "+result);
				
				}
				if(Start_Box.getSelectedItem().equals("EUR") && End_Box.getSelectedItem().equals("EUR"))
				{
					
					lbl_Result.setText("Same Currency");
				}
				if(Start_Box.getSelectedItem().equals("USD") && End_Box.getSelectedItem().equals("USD"))
				{
					
					lbl_Result.setText("Same Currency");
				
				}
				//INR to USD and ViceVersa
				if(Start_Box.getSelectedItem().equals("INR") && End_Box.getSelectedItem().equals("USD"))
				{
					result = input/61.06;
					lbl_Result.setText("$ "+result);
				}
				if(Start_Box.getSelectedItem().equals("USD") && End_Box.getSelectedItem().equals("INR"))
				{
					result = input*61.06;
					lbl_Result.setText("Rs "+result);
				
				}
				if(Start_Box.getSelectedItem().equals("INR") && End_Box.getSelectedItem().equals("INR"))
				{
					
					lbl_Result.setText("Same Currency");
				}
				//INR to EUR and ViceVersa
				
				if(Start_Box.getSelectedItem().equals("INR") && End_Box.getSelectedItem().equals("EUR"))
				{
					result = input*0.01132;
					lbl_Result.setText("Eu "+result);
				}
				if(Start_Box.getSelectedItem().equals("EUR") && End_Box.getSelectedItem().equals("INR"))
				{
					result = input*88.37497;
					lbl_Result.setText("Rs "+result);
				
				}
			}
		});
		btn_Convert.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btn_Convert.setBounds(227, 319, 183, 46);
		contentPane.add(btn_Convert);
		
		JButton btn_Exit = new JButton("Exit");
		btn_Exit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
				AppHome home=new AppHome();
				home.setVisible(true);
				dispose();
			}
		});
		btn_Exit.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btn_Exit.setBounds(436, 319, 128, 46);
		contentPane.add(btn_Exit);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.TRAILING);
		lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\Shrishti Vishwakarma\\Desktop\\Eclipse\\Project imgs\\CurrencyWall.jpg"));
		lblNewLabel_1.setBounds(0, 0, 620, 500);
		contentPane.add(lblNewLabel_1);
	}
}
