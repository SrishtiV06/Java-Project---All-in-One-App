package test1;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class PBall extends Rectangle{

	Random random;
	int xVelocity;
	int yVelocity;
	int initialSpeed = 2;
	
	PBall(int x, int y, int width, int height){        //Constructor
		super(x,  y, width, height);    //calling of super constructor tp assign parameters
		random = new Random();
		int randomXdirection = random.nextInt(2);
		if(randomXdirection == 0)
			randomXdirection--;
		setXdirection(randomXdirection * initialSpeed);
		
		int randomYdirection = random.nextInt(2);
		if(randomYdirection == 0)
			randomYdirection--;
		setYdirection(randomYdirection * initialSpeed);
	}
    public void setXdirection(int randomXDirection) {
    	xVelocity = randomXDirection;
    }
    public void setYdirection(int randomYDirection) {
    	yVelocity = randomYDirection;
    }
    public void move() {
    	x += xVelocity;
    	y += yVelocity;
    }
    public void draw(Graphics g) {
    	g.setColor(Color.white);
    	g.fillOval(x, y, height, width);
    }
    
}
