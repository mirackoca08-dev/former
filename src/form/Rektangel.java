/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package form;

import java.awt.Graphics;

/**
 *
 * @author alejo04
 */
public class Rektangel extends Form{
private boolean fylld;
    public Rektangel(int yP, int xP, boolean f) {
        super(yP, xP);
        this.fylld = f;
    }

    @Override
    public void draw(Graphics g) {
        
    }

    @Override
    public String whatAmI() {
        return "rektangel";
    }
    
}
