package test1;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JPasswordField;
import java.awt.event.ActionListener;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;

public class SignUp extends JFrame {

	private JPanel contentPane;
	private JTextField textField_username;
	private JTextField textField_phone;
	private JTextField textField_email;
	private JTextField textField_name;
	private JPasswordField passwordField;
	private JPasswordField confirm_password;

   
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SignUp frame = new SignUp();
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
	public SignUp() {
		setTitle("All In One App");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 713, 532);
		contentPane = new JPanel();
		contentPane.setBorder(new LineBorder(new Color(0, 0, 128), 4, true));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		setLocationRelativeTo(null);
		setResizable(false);
		
		
		JLabel lblNewLabel_6 = new JLabel("Name:");
		lblNewLabel_6.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_6.setBounds(130, 67, 145, 24);
		contentPane.add(lblNewLabel_6);
		
		confirm_password = new JPasswordField();
		
		JLabel lblNewLabel_4 = new JLabel("Email ID:");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_4.setBounds(130, 116, 145, 24);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_7 = new JLabel("Contact No:");
		lblNewLabel_7.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_7.setBounds(130, 162, 145, 24);
		contentPane.add(lblNewLabel_7);
		
		JLabel lblNewLabel_5 = new JLabel("Username:");
		lblNewLabel_5.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_5.setBounds(130, 207, 145, 24);
		contentPane.add(lblNewLabel_5);
		
		JLabel lblNewLabel_8 = new JLabel("Password:");
		lblNewLabel_8.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_8.setBounds(130, 253, 145, 24);
		contentPane.add(lblNewLabel_8);
		
		JLabel lblNewLabel_9 = new JLabel("Confirm Password:");
		lblNewLabel_9.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_9.setBounds(130, 298, 167, 24);
		contentPane.add(lblNewLabel_9);
		
		textField_username = new JTextField();
		textField_username.setFont(new Font("Tahoma", Font.PLAIN, 17));
		textField_username.setColumns(10);
		textField_username.setBounds(307, 207, 225, 23);
		contentPane.add(textField_username);
		
		textField_phone = new JTextField();
		textField_phone.setFont(new Font("Tahoma", Font.PLAIN, 17));
		textField_phone.setColumns(10);
		textField_phone.setBounds(307, 162, 225, 23);
		contentPane.add(textField_phone);
		
		textField_email = new JTextField();
		textField_email.setFont(new Font("Tahoma", Font.PLAIN, 17));
		textField_email.setColumns(10);
		textField_email.setBounds(307, 116, 271, 23);
		contentPane.add(textField_email);
		
		textField_name = new JTextField();
		textField_name.setFont(new Font("Tahoma", Font.PLAIN, 17));
		textField_name.setColumns(10);
		textField_name.setBounds(307, 67, 271, 23);
		contentPane.add(textField_name);
		
		JButton btnNewButton_3 = new JButton("Reset");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textField_name.setText(null);
				textField_email.setText(null);
				textField_phone.setText(null);
				textField_username.setText(null);
				confirm_password.setText(null);
				passwordField.setText(null);
			}
		});
		btnNewButton_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnNewButton_3.setBounds(457, 374, 121, 41);
		contentPane.add(btnNewButton_3);
		
		
		
		JButton btnNewButton_2 = new JButton("Sign Up");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                String name=textField_name.getText();
                String email=textField_email.getText();
                int phone=Integer.parseInt(textField_phone.getText());
                String username=textField_username.getText();
				String password=new String(passwordField.getPassword());                
				String conpassword=new String(confirm_password.getPassword());
				
                try {
                	
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/all_in_one_app","root","root");
					java.sql.PreparedStatement stmt=con.prepareStatement("insert into register(name, email,phone,username,password,confirm_password) values('"+name+"','"+email+"','"+phone+"','"+username+"','"+password+"','"+conpassword+"')");
						int i=stmt.executeUpdate();
						if (i != 0) {
							JOptionPane.showMessageDialog(btnNewButton_2, "Registered Successfully");
							
							dispose();
							Login log=new Login();
							log.setVisible(true);
							
						}			
						
				}
                catch (Exception e2) {
					// TODO Auto-generated catch block 	
				}
               
				
			}
		});
		btnNewButton_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnNewButton_2.setBounds(284, 374, 145, 41);
		contentPane.add(btnNewButton_2);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(307, 253, 176, 26);
		contentPane.add(passwordField);
		
		
		confirm_password.setBounds(307, 298, 176, 26);
		contentPane.add(confirm_password);
		
		JLabel lblNewLabel_1 = new JLabel("Sign Up");
		lblNewLabel_1.setForeground(new Color(128, 0, 0));
		lblNewLabel_1.setFont(new Font("Stencil", Font.BOLD, 30));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setBounds(220, 20, 167, 31);
		contentPane.add(lblNewLabel_1);
		
		JButton btnNewButton_3_1 = new JButton("Back");
		btnNewButton_3_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Login log=new Login();
				log.setVisible(true);
				dispose();
			}
		});
		btnNewButton_3_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnNewButton_3_1.setBounds(130, 374, 121, 41);
		contentPane.add(btnNewButton_3_1);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\Shrishti Vishwakarma\\Desktop\\Eclipse\\Project imgs\\signWall.jpg"));
		lblNewLabel.setBounds(0, 0, 709, 504);
		contentPane.add(lblNewLabel);
	}
}
