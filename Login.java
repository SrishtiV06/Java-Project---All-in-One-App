package test1;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JCheckBox;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import java.awt.Color;

public class Login extends JFrame {

	private JPanel contentPane;
	private JTextField textField;
	private JPasswordField passwordField;

	/**
	 * Launch the application.
	 */
	static Login frame = new Login();
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
				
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
	public Login() {
		setTitle("All In One App");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 671, 470);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		setLocationRelativeTo(null);
		setResizable(false);
		
		JLabel lblNewLabel = new JLabel("Username:");
		lblNewLabel.setForeground(Color.BLACK);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 23));
		lblNewLabel.setBounds(154, 109, 118, 30);
		contentPane.add(lblNewLabel);
		
		textField = new JTextField();
		textField.setFont(new Font("Tahoma", Font.PLAIN, 18));
		textField.setBounds(282, 109, 259, 30);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JLabel lblPassword = new JLabel("Password:");
		lblPassword.setFont(new Font("Tahoma", Font.PLAIN, 23));
		lblPassword.setBounds(154, 170, 118, 30);
		contentPane.add(lblPassword);
		
		JCheckBox chkpassword = new JCheckBox("Show Password");
		chkpassword.setBackground(new Color(135, 206, 235));
		chkpassword.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(chkpassword.isSelected())
				{
					passwordField.setEchoChar((char)0);
				}
				else
					passwordField.setEchoChar('*');
			}
		});
		chkpassword.setFont(new Font("Tahoma", Font.PLAIN, 20));
		chkpassword.setBounds(282, 206, 165, 30);
		contentPane.add(chkpassword);
		
		JButton btnNewButton = new JButton("Login");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			
				String username=textField.getText();
				    int s=0;
					String Password=new String(passwordField.getPassword());
					int f=0;
					if(textField.getText().isEmpty() && Password.isEmpty()) {
						JOptionPane.showMessageDialog(btnNewButton, "Please enter login details");
						//dispose();
						//frame.setVisible(true);
						AppHome home=new AppHome();
						home.setVisible(false);
						
					}
					else {
						try {
									 Class.forName("com.mysql.cj.jdbc.Driver"); //register the driver class
									 Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/all_in_one_app","root","root");
									 Statement stmt1=con.createStatement();
									 ResultSet rs=stmt1.executeQuery("select username , confirm_password from register");
									 while(rs.next())
									 {
									if(rs.getString("username").equals(username) && rs.getString("confirm_password").equals(Password))
									     {
										 	f=1;
										 	}
									else if(rs.getString("username").equals(username) && !rs.getString("confirm_password").equals(Password))
									   {
										s=1;
										}
									 }
								
									 if(f==1) 
									    {
										 AppHome home=new AppHome();
											home.setVisible(true);
											dispose();
										 JOptionPane.showMessageDialog(null, "LOGIN Successfully!");
										 
										 }
		
									 else 
									    {
										 
										 JOptionPane.showMessageDialog(null, "Eneter correct username or password");
										 frame.setVisible(true);
										}
												 
									}
										catch(Exception m) 
						               {
										m.printStackTrace();
										}				
								}
						}
		});   
		
		
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 25));
		btnNewButton.setBounds(182, 310, 141, 37);
		contentPane.add(btnNewButton);
		
		JButton btnSignUp = new JButton("Sign Up");
		btnSignUp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				SignUp obj9=new SignUp();
				
				obj9.setVisible(true);
				dispose();
			}
		});
		btnSignUp.setFont(new Font("Tahoma", Font.PLAIN, 25));
		btnSignUp.setBounds(352, 310, 141, 37);
		contentPane.add(btnSignUp);
		
		passwordField = new JPasswordField();
		passwordField.setEchoChar('*');
		passwordField.setFont(new Font("Tahoma", Font.PLAIN, 18));
		passwordField.setBounds(282, 170, 259, 31);
		contentPane.add(passwordField);
		
		JLabel lblNewLabel_1 = new JLabel("Login ");
		lblNewLabel_1.setForeground(new Color(128, 0, 0));
		lblNewLabel_1.setFont(new Font("Stencil", Font.PLAIN, 30));
		lblNewLabel_1.setBounds(282, 30, 95, 37);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("C:\\Users\\Shrishti Vishwakarma\\Desktop\\Eclipse\\Project imgs\\logWall.jpg"));
		lblNewLabel_2.setBounds(0, 0, 667, 446);
		contentPane.add(lblNewLabel_2);
	}
}
