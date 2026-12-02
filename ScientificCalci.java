package test1;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JRadioButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ButtonGroup;
import javax.swing.border.LineBorder;

public class ScientificCalci extends JFrame {

	private JPanel contentPane;
	private JTextField textField;
	
	double First;
	double Second;
	double result;
	String operation;
	String ans;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private final ButtonGroup buttonGroup_1 = new ButtonGroup();
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ScientificCalci frame = new ScientificCalci();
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
	public ScientificCalci() {
		setTitle("Scientific Calculator");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 460, 733);
		contentPane = new JPanel();
		contentPane.setForeground(new Color(0, 0, 0));
		contentPane.setBackground(new Color(216, 191, 216));
		contentPane.setBorder(new LineBorder(new Color(153, 50, 204), 4, true));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		setLocationRelativeTo(null);
		setResizable(false);
		
		
		JLabel lblNewLabel = new JLabel("  Scientific Calculator");
		lblNewLabel.setFont(new Font("Perpetua Titling MT", Font.BOLD, 28));
		lblNewLabel.setBounds(22, 10, 410, 44);
		contentPane.add(lblNewLabel);
		
		textField = new JTextField();
		textField.setEnabled(false);
		textField.setFont(new Font("Trebuchet MS", Font.PLAIN, 20));
		textField.setBounds(22, 54, 410, 85);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JButton btnRoot = new JButton("\u221A");
		btnRoot.setEnabled(false);
		btnRoot.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				double a=Math.sqrt(Double.parseDouble(textField.getText()));
				textField.setText(" ");
				textField.setText(textField.getText()+a); //storing & displaying
				
			}
		});
		btnRoot.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnRoot.setBounds(10, 181, 76, 63);
		contentPane.add(btnRoot);
		
		JButton btnExp = new JButton("e^x");
		btnExp.setEnabled(false);
		btnExp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				  double a=Math.exp(Double.parseDouble(textField.getText()));  //take a no. from user perform the sin operation and store the result
				  textField.setText(" ");  //set text
				  textField.setText(textField.getText()+a);  // display the answer
				  
			}
		});
		btnExp.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnExp.setBounds(98, 181, 76, 63);
		contentPane.add(btnExp);
		
		JButton btnSin = new JButton("Sin");
		btnSin.setEnabled(false);
		btnSin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			  double a=Math.sin(Double.parseDouble(textField.getText()));  //take a no. from user perform the sin operation and store the result
			  textField.setText(" ");  //set text
			  textField.setText(textField.getText()+a);  // display the answer
			  
			}
		});
		btnSin.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnSin.setBounds(184, 181, 76, 63);
		contentPane.add(btnSin);
		
		JButton btnCos = new JButton("Cos");
		btnCos.setEnabled(false);
		btnCos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				double a=Math.cos(Double.parseDouble(textField.getText()));
				textField.setText(" ");
				textField.setText(textField.getText()+a);
				
			}
		});
		btnCos.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnCos.setBounds(270, 181, 76, 63);
		contentPane.add(btnCos);
		
		JButton btnTan = new JButton("Tan");
		btnTan.setEnabled(false);
		btnTan.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				double a=Math.tan(Double.parseDouble(textField.getText()));
				textField.setText(" ");
				textField.setText(textField.getText()+a);
				
			}
		});
		btnTan.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnTan.setBounds(356, 181, 76, 63);
		contentPane.add(btnTan);
		
		JButton btn1X = new JButton("1/x");
		btn1X.setEnabled(false);
		btn1X.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				double a=1/(Double.parseDouble(textField.getText()));
				textField.setText(" ");
				textField.setText(textField.getText()+a);
				
			}
		});
		btn1X.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btn1X.setBounds(10, 254, 76, 63);
		contentPane.add(btn1X);
		
		JButton btnLog = new JButton("Log");
		btnLog.setEnabled(false);
		btnLog.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				double a=Math.log(Double.parseDouble(textField.getText()));
				textField.setText(" ");
				textField.setText(textField.getText()+a);
				
			}
		});
		btnLog.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnLog.setBounds(98, 254, 76, 63);
		contentPane.add(btnLog);
		
		JButton btnXY = new JButton("X^Y");
		btnXY.setEnabled(false);
		btnXY.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				First=Double.parseDouble(textField.getText());
				textField.setText(" ");
				operation="X^Y";
				
			}
		});
		btnXY.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnXY.setBounds(10, 327, 76, 63);
		contentPane.add(btnXY);
		
		JButton btnX3 = new JButton("X^3");
		btnX3.setEnabled(false);
		btnX3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				double a=(Double.parseDouble(textField.getText()));
				a=a*a*a;    //operation
				textField.setText(" ");
				textField.setText(textField.getText()+a); //storing & displaying
				
			}
		});
		btnX3.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnX3.setBounds(10, 400, 76, 63);
		contentPane.add(btnX3);
		
		JButton btnX2 = new JButton("X^2");
		btnX2.setEnabled(false);
		btnX2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				double a=(Double.parseDouble(textField.getText()));
				a=a*a;    //operation
				textField.setText(" ");
				textField.setText(textField.getText()+a); //storing & displaying
				
			}
		});
		btnX2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnX2.setBounds(10, 473, 76, 63);
		contentPane.add(btnX2);
		
		JButton btn_Factorial = new JButton("n!");
		btn_Factorial.setEnabled(false);
		btn_Factorial.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				double a=Double.parseDouble(textField.getText());  //take a no from user
				double fact=1;  //declare fact variable which hold 1
				 while(a!=0)
				  {    
				      fact=fact*a; 
				      a--;
				  } 
				  textField.setText(" ");  
				  textField.setText(textField.getText()+fact);   //store in fact variable
			}
		});
		btn_Factorial.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btn_Factorial.setBounds(10, 546, 76, 63);
		contentPane.add(btn_Factorial);
		
		JButton btnSinh = new JButton("Sinh");
		btnSinh.setEnabled(false);
		btnSinh.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				double a=Math.sinh(Double.parseDouble(textField.getText()));
				textField.setText(" ");
				textField.setText(textField.getText()+a);
				
			}
		});
		btnSinh.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnSinh.setBounds(184, 254, 76, 63);
		contentPane.add(btnSinh);
		
		JButton btnPlusMinus = new JButton("+/-");
		btnPlusMinus.setEnabled(false);
		btnPlusMinus.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				double a=Double.parseDouble(String.valueOf(textField.getText()));  //store no. entered by user
				a=a*(-1);  // do operation
				textField.setText(String.valueOf(a));  //to convert int to string
				
			}
		});
		btnPlusMinus.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnPlusMinus.setBounds(10, 618, 76, 63);
		contentPane.add(btnPlusMinus);
		
		JButton btnBack = new JButton("\uF0E7");
		btnBack.setEnabled(false);
		btnBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String backspace = null;    //String declaration
				if(textField.getText().length()>0)    //length Check
				{
				  StringBuilder str=new StringBuilder(textField.getText());  	//Declare StringBuilder object
				  str.deleteCharAt(textField.getText().length()-1);   //reduce size of string to 1
				  backspace=str.toString();  //Display new string  
				  textField.setText(backspace);
				}
				
			}
		});
		btnBack.setForeground(Color.RED);
		btnBack.setFont(new Font("Wingdings", Font.BOLD, 20));
		btnBack.setBounds(98, 327, 76, 63);
		contentPane.add(btnBack);
		
		JButton btn0 = new JButton("0");
		btn0.setEnabled(false);
		btn0.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String number=textField.getText()+btn0.getText();  //declare a string to get text from user
				textField.setText(number);   //set the text to text field
				
			}
		});
		btn0.setFont(new Font("Tahoma", Font.BOLD, 20));
		btn0.setBounds(98, 618, 162, 63);
		contentPane.add(btn0);
		
		JButton btnDot = new JButton(".");
		btnDot.setEnabled(false);
		btnDot.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				

				String number=textField.getText()+btnDot.getText();
				textField.setText(number);
				
			}
		});
		btnDot.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnDot.setBounds(270, 618, 76, 63);
		contentPane.add(btnDot);
		
		JButton btnEqual = new JButton("=");
		btnEqual.setEnabled(false);
		btnEqual.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Second=Double.parseDouble(textField.getText());   //store the input into second no
				if(operation=="+")
				{
					result=First + Second;
					ans=String.format("%.2f", result);   // convert the string and store the result in answer
					textField.setText(ans);
				}
				else if(operation=="-")
				{
					result=First - Second;
					ans=String.format("%.2f", result);
					textField.setText(ans);
				}
				else if(operation=="*")
				{
					result=First * Second;
					ans=String.format("%.2f", result);
					textField.setText(ans);
				}
				else if(operation=="/")
				{
					result=First / Second;
					ans=String.format("%.2f", result);
					textField.setText(ans);
				}
				else if(operation=="%")
				{
					result=First % Second;
					ans=String.format("%.2f", result);
					textField.setText(ans);
				}
				else if(operation=="X^Y")
				{
					double resultt=1; 
					for(int i=0; i<Second; i++)  //to make it work
					{
					resultt=First * Second;
					}
					ans=String.format("%.2f", resultt);
					textField.setText(ans);
				}
				
			}
		});
		btnEqual.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnEqual.setBounds(356, 618, 76, 63);
		contentPane.add(btnEqual);
		
		JButton btnTanh = new JButton("Tanh");
		btnTanh.setEnabled(false);
		btnTanh.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				double a=Math.tanh(Double.parseDouble(textField.getText()));
				textField.setText(" ");
				textField.setText(textField.getText()+a);
				
			}
		});
		btnTanh.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnTanh.setBounds(356, 254, 76, 63);
		contentPane.add(btnTanh);
		
		JButton btnAdd = new JButton("+");
		btnAdd.setEnabled(false);
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				First=Double.parseDouble(textField.getText());
				textField.setText(" ");
				operation="+";
				
			}
		});
		btnAdd.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnAdd.setBounds(356, 327, 76, 63);
		contentPane.add(btnAdd);
		
		JButton btnSub = new JButton("-");
		btnSub.setEnabled(false);
		btnSub.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				First=Double.parseDouble(textField.getText());
				textField.setText(" ");
				operation = "-";
				
			}
		});
		btnSub.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnSub.setBounds(356, 400, 76, 63);
		contentPane.add(btnSub);
		
		JButton btnMulti = new JButton("*");
		btnMulti.setEnabled(false);
		btnMulti.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				

				First=Double.parseDouble(textField.getText());
				textField.setText(" ");
				operation="*";
				
			}
		});
		btnMulti.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnMulti.setBounds(356, 473, 76, 63);
		contentPane.add(btnMulti);
		
		JButton btnDiv = new JButton("/");
		btnDiv.setEnabled(false);
		btnDiv.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				First=Double.parseDouble(textField.getText());
				textField.setText(" ");
				operation="/";
				
			}
		});
		btnDiv.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnDiv.setBounds(356, 546, 76, 63);
		contentPane.add(btnDiv);
		
		JButton btn1 = new JButton("1"); 
		btn1.setEnabled(false);
		btn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn1.getText();  //declare a string to get text from user
				textField.setText(number);   //set the text to text field
			}
		});
		btn1.setFont(new Font("Tahoma", Font.BOLD, 20));
		btn1.setBounds(98, 546, 76, 63);
		contentPane.add(btn1);
		
		JButton btn2 = new JButton("2");
		btn2.setEnabled(false);
		btn2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn2.getText();
				textField.setText(number);
			}
		});
		btn2.setFont(new Font("Tahoma", Font.BOLD, 20));
		btn2.setBounds(184, 546, 76, 63);
		contentPane.add(btn2);
		
		JButton btn3 = new JButton("3");
		btn3.setEnabled(false);
		btn3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String number=textField.getText()+btn3.getText();
				textField.setText(number);
			}
		});
		btn3.setFont(new Font("Tahoma", Font.BOLD, 20));
		btn3.setBounds(270, 546, 76, 63);
		contentPane.add(btn3);
		
		JButton btn6 = new JButton("6");
		btn6.setEnabled(false);
		btn6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String number=textField.getText()+btn6.getText();
				textField.setText(number);
				
			}
		});
		btn6.setFont(new Font("Tahoma", Font.BOLD, 20));
		btn6.setBounds(270, 473, 76, 63);
		contentPane.add(btn6);
		
		JButton btn9 = new JButton("9");
		btn9.setEnabled(false);
		btn9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				

				String number=textField.getText()+btn9.getText();
				textField.setText(number);
				
			}
		});
		btn9.setFont(new Font("Tahoma", Font.BOLD, 20));
		btn9.setBounds(270, 400, 76, 63);
		contentPane.add(btn9);
		
		JButton btnPer = new JButton("%");
		btnPer.setEnabled(false);
		btnPer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				First=Double.parseDouble(textField.getText());
				textField.setText(" ");
				operation = "%";
			}
		});
		btnPer.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnPer.setBounds(270, 327, 76, 63);
		contentPane.add(btnPer);
		
		JButton btnCosh = new JButton("Cosh");
		btnCosh.setEnabled(false);
		btnCosh.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				double a=Math.cosh(Double.parseDouble(textField.getText()));
				textField.setText(" ");
				textField.setText(textField.getText()+a);
				
			}
		});
		btnCosh.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnCosh.setBounds(270, 254, 76, 63);
		contentPane.add(btnCosh);
		
		JButton btn4 = new JButton("4");
		btn4.setEnabled(false);
		btn4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String number=textField.getText()+btn4.getText();
				textField.setText(number);
				
			}
		});
		btn4.setFont(new Font("Tahoma", Font.BOLD, 20));
		btn4.setBounds(98, 473, 76, 63);
		contentPane.add(btn4);
		
		JButton btn7 = new JButton("7");
		btn7.setEnabled(false);
		btn7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String number=textField.getText()+btn7.getText();  //declare a string to get text from user
				textField.setText(number);   //set the text to text field
				
			}
		});
		btn7.setFont(new Font("Tahoma", Font.BOLD, 20));
		btn7.setBounds(98, 400, 76, 63);
		contentPane.add(btn7);
		
		JButton btnClear = new JButton("C");
		btnClear.setEnabled(false);
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				textField.setText(null);
				
			}
		});
		btnClear.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnClear.setBounds(184, 327, 76, 63);
		contentPane.add(btnClear);
		
		JButton btn8 = new JButton("8");
		btn8.setEnabled(false);
		btn8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String number=textField.getText()+btn1.getText(); 
				textField.setText(number);   
			}
		});
		btn8.setFont(new Font("Tahoma", Font.BOLD, 20));
		btn8.setBounds(184, 400, 76, 63);
		contentPane.add(btn8);
		
		JButton btn5 = new JButton("5");
		btn5.setEnabled(false);
		btn5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String number=textField.getText()+btn5.getText();
				textField.setText(number);
				
			}
		});
		btn5.setFont(new Font("Tahoma", Font.BOLD, 20));
		btn5.setBounds(184, 473, 76, 63);
		contentPane.add(btn5);
		
		JRadioButton rdbtnOn = new JRadioButton("ON");
		rdbtnOn.setBackground(new Color(216, 191, 216));
		rdbtnOn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				btn1.setEnabled(true);
				btn2.setEnabled(true);
				btn3.setEnabled(true);
				btn4.setEnabled(true);
				btn5.setEnabled(true);
				btn6.setEnabled(true);
				btn7.setEnabled(true);
				btn8.setEnabled(true);
				btn9.setEnabled(true);
				btn0.setEnabled(true);
				
				btnDot.setEnabled(true);
				btnAdd.setEnabled(true);
				btnSub.setEnabled(true);
				btnMulti.setEnabled(true);
				btnDiv.setEnabled(true);
				btnPer.setEnabled(true);
				btnEqual.setEnabled(true);
				
				btnClear.setEnabled(true);
				btnBack.setEnabled(true);
				
				btnSin.setEnabled(true);
				btnCos.setEnabled(true);
				btnTan.setEnabled(true);
				btnSinh.setEnabled(true);
				btnCosh.setEnabled(true);
				btnTanh.setEnabled(true);
				btnLog.setEnabled(true);
				
				btnExp.setEnabled(true);
				btnRoot.setEnabled(true);
				btn1X.setEnabled(true);
				btnXY.setEnabled(true);
				btnX3.setEnabled(true);
				btnX2.setEnabled(true);
				btn_Factorial.setEnabled(true);
				btnPlusMinus.setEnabled(true);
				
				textField.setEnabled(true);
			}
		});
		buttonGroup_1.add(rdbtnOn);
		rdbtnOn.setFont(new Font("Verdana", Font.BOLD, 20));
		rdbtnOn.setBounds(22, 147, 76, 28);
		contentPane.add(rdbtnOn);
		
		JRadioButton rdbtnOff = new JRadioButton("OFF");
		rdbtnOff.setBackground(new Color(216, 191, 216));
		rdbtnOff.setSelected(true);
		buttonGroup_1.add(rdbtnOff);
		rdbtnOff.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				textField.setText(null);
				btn1.setEnabled(false);
				btn2.setEnabled(false);
				btn3.setEnabled(false);
				btn4.setEnabled(false);
				btn5.setEnabled(false);
				btn6.setEnabled(false);
				btn7.setEnabled(false);
				btn8.setEnabled(false);
				btn9.setEnabled(false);
				btn0.setEnabled(false);
				
				btnDot.setEnabled(false);
				btnAdd.setEnabled(false);
				btnSub.setEnabled(false);
				btnMulti.setEnabled(false);
				btnDiv.setEnabled(false);
				btnPer.setEnabled(false);
				btnEqual.setEnabled(false);
				
				btnClear.setEnabled(false);
				btnBack.setEnabled(false);
				
				btnSin.setEnabled(false);
				btnCos.setEnabled(false);
				btnTan.setEnabled(false);
				btnSinh.setEnabled(false);
				btnCosh.setEnabled(false);
				btnTanh.setEnabled(false);
				btnLog.setEnabled(false);
				
				btnExp.setEnabled(false);
				btnRoot.setEnabled(false);
				btn1X.setEnabled(false);
				btnXY.setEnabled(false);
				btnX3.setEnabled(false);
				btnX2.setEnabled(false);
				btn_Factorial.setEnabled(false);
				btnPlusMinus.setEnabled(false);
				
				textField.setEnabled(false);
			}
		});
		rdbtnOff.setFont(new Font("Verdana", Font.BOLD, 20));
		rdbtnOff.setBounds(98, 147, 76, 28);
		contentPane.add(rdbtnOff);
		
		JButton btnNewButton = new JButton("Exit");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
				AppHome home=new AppHome();
				home.setVisible(true);
				dispose();
			}
		});
		btnNewButton.setFont(new Font("Microsoft YaHei UI", Font.PLAIN, 20));
		btnNewButton.setBounds(356, 142, 73, 29);
		contentPane.add(btnNewButton);
	}

}
