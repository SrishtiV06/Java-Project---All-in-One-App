package test1;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class PScore extends Rectangle{
	
	static int GAME_WIDTH;
	static int GAME_HEIGHT;
	int player1;
	int player2;
	
	PScore(int GAME_WIDTH, int GAME_HEIGHT){       //Constructor
		PScore.GAME_WIDTH = GAME_WIDTH;
		PScore.GAME_HEIGHT = GAME_HEIGHT;
	}

    public void draw(Graphics g) {
    	g.setColor(Color.white);
    	g.setFont(new Font("Consolas", Font.PLAIN, 60));
    	//draw line in middle
    	g.drawLine(GAME_WIDTH/2, 0, GAME_WIDTH/2, GAME_HEIGHT);
    	//draw score
    	g.drawString(String.valueOf(player1/10) + String.valueOf(player1 % 10), (GAME_WIDTH/2)-85, 50);
    	g.drawString(String.valueOf(player2/10) + String.valueOf(player2 % 10), (GAME_WIDTH/2)+20, 50);
    }
}
