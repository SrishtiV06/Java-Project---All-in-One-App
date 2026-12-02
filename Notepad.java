package test1;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.AbstractAction;
import java.awt.event.ActionEvent;
import java.awt.*;
import javax.swing.Action;
import javax.swing.JFileChooser;

import java.io.BufferedWriter;
import java.io.File;

import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class Notepad extends JFrame {

	private JFrame frmNotepad;
	private JPanel contentPane;
	private final Action action = new SwingAction();

	JTextArea textArea = new JTextArea();
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Notepad frame = new Notepad();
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
	
	public Notepad() {
		setBackground(new Color(176, 196, 222));
		setTitle("Notepad");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1227, 678);
		setLocationRelativeTo(null);
		setResizable(false);
		
		JMenuBar menuBar = new JMenuBar();
		menuBar.setBackground(new Color(102, 205, 170));
		setJMenuBar(menuBar);
		
		JMenu mnNewMenu = new JMenu("File");
		menuBar.add(mnNewMenu);
		
		
		
		JMenuItem mntmNewMenuItem = new JMenuItem("New");
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				textArea.setText("");
			}
		});
		mnNewMenu.add(mntmNewMenuItem);
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("Open");
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			
		

			public void actionPerformed(ActionEvent e) {
				
				
				JFileChooser fileChooser = new JFileChooser();
				
				
				int result = fileChooser.showOpenDialog(frmNotepad);                         //getParent());
				
				if(result == JFileChooser.APPROVE_OPTION) 
				{
					try {
						Scanner sc = new Scanner(new FileReader(fileChooser.getSelectedFile().getPath()));
						while(sc.hasNext()) {
							textArea.append(sc.nextLine() + "\n");
						}
					} 
					catch (FileNotFoundException e1) {
						JOptionPane.showMessageDialog(null, e);
					}
					
				}   
				
				
				
			}
		});
		mnNewMenu.add(mntmNewMenuItem_1);
		
		JMenuItem mntmNewMenuItem_2 = new JMenuItem("Save");
		mntmNewMenuItem_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				JFileChooser save = new JFileChooser();
				int choice = save.showSaveDialog(frmNotepad);
				
				if(choice == JFileChooser.APPROVE_OPTION)
				{
					try {
						BufferedWriter bf = new BufferedWriter(new FileWriter(save.getSelectedFile().getPath()));
						bf.write(textArea.getText());
						bf.close();
					} 
					catch (IOException e1) {
						JOptionPane.showMessageDialog(null, e);
					}
					
				}  
			}
		});
		mnNewMenu.add(mntmNewMenuItem_2);
		
		JMenu mnNewMenu_1 = new JMenu("Format");
		menuBar.add(mnNewMenu_1);
		
		JMenuItem ON = new JMenuItem("Font Wrap ON");
		JMenuItem OFF = new JMenuItem("Font Wrap OFF");
		
		OFF.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ON.setFont(new Font("Arial", Font.BOLD, 12));
				OFF.setFont(new Font("Arial", Font.PLAIN, 12));
				
				textArea.setLineWrap(false);
			}
		});
		
		
		ON.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ON.setFont(new Font("Arial", Font.BOLD, 12));
				OFF.setFont(new Font("Arial", Font.PLAIN, 12));
				
				textArea.setLineWrap(true);
			}
		});
		mnNewMenu_1.add(ON);
		
		
		mnNewMenu_1.add(OFF);
		
		JMenu mnNewMenu_2 = new JMenu("Exit");
		menuBar.add(mnNewMenu_2);
		
		JMenuItem mntmNewMenuItem_3 = new JMenuItem("Home");
		mntmNewMenuItem_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AppHome home=new AppHome();
				home.setVisible(true);
				dispose();
			}
		});
		mnNewMenu_2.add(mntmNewMenuItem_3);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
		scrollPane.setBounds(10, 10, 1203, 608);
		contentPane.add(scrollPane);
		textArea.setFont(new Font("Arial", Font.PLAIN, 15));
		
		scrollPane.setViewportView(textArea);
	}
	private class SwingAction extends AbstractAction {
		public SwingAction() {
			putValue(NAME, "SwingAction");
			putValue(SHORT_DESCRIPTION, "Some short description");
		}
		public void actionPerformed(ActionEvent e) {
		}
	}
}
