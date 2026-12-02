package test1;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.border.TitledBorder;

public class Pong_Frame extends JFrame{
	
	Pong_Panel panel;
	
    
	
	Pong_Frame(){    //Constructor
		
		panel = new Pong_Panel();
		getContentPane().add(panel);
		panel.setLayout(null);
		this.setTitle("Pong Game");
		this.setResizable(true);
		this.setBackground(Color.black);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.pack();
		this.setVisible(true);
		this.setLocationRelativeTo(null);
		
		JMenuBar menuBar = new JMenuBar();
		menuBar.setBackground(new Color(216, 191, 216));
		setJMenuBar(menuBar);
		
		JMenu mnNewMenu = new JMenu("Exit");
		menuBar.add(mnNewMenu);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("Home");
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AppHome home=new AppHome();
				home.setVisible(true);
				dispose();
			}
		});
		mnNewMenu.add(mntmNewMenuItem);
	
		
	}
}
