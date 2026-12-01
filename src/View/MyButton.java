package View;


import java.awt.Color;
import javax.swing.JButton;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class MyButton extends JButton {

    public MyButton() {
        setOpaque(true);
        setBackground(new java.awt.Color(0, 0, 0));

        setFont(new java.awt.Font("Cascadia Mono", 0, 24)); // NOI18N

        setForeground(new java.awt.Color(255, 255, 255));

        setText("Hit");

        setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        setFocusable(false);
    }
    
    
    
}
