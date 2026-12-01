/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import java.util.Random;

/**
 *
 * @author USER
 */
public class Card {
    public int number;

    public Card() {
        number = generateNumber();
    }
    public Card(int number) {
        this.number = number;
    }
    
    public static int generateNumber(){
        return new Random().nextInt(1, 10)+1;
    }
    
    
}
