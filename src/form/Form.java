/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package form;
import java.awt.Point;
import java.awt.Color;
import java.awt.Graphics;
/**
 *
 * @author mirko04
 */
public abstract class Form {

    private int yPos;
    private int xPos;
    private boolean running;
    private boolean positivRiktning;
    private Color color;

    public Form(int yP, int xP) {
        this.yPos = yP;
        this.xPos = xP;
    }

    public int getXpos() {
        return this.xPos;
    }

    public int getYpos() {
        return this.yPos;
    }
    
    public Point getPos(){
        return new Point(xPos , yPos);
    }
    
    public void setRunning(boolean run){
        this.running=run;
    }
    
    public void move(int x, int y){
        
    }
    
    public abstract void draw(Graphics g);
    public abstract String whatAmI();
    
}
