/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package form;

import java.awt.Graphics;

/**
 *
 * @author mirko04
 */
public class Cirkel extends Form {
private int radie;
private boolean fylld;
    public Cirkel(int yP, int xP, int r, boolean f) {
        super(yP, xP);
        this.radie = r;
        this.fylld = f;
    }

    @Override
    public void draw(Graphics g) {
        
    }

    @Override
    public String whatAmI() {
        return "Cirkel";
    }
    
}
