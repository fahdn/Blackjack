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
public class DealerSpeak {
    private static String []winSpeak = 
    {
        "Oh noo, you won!",
        "Mhmm.. you must be cheating man!..",
        
    };
    private static String []lostSpeak = 
    {
        "You are easy.",
        "My son play better than you.",
        "You're a piece of cake",
        "Haha! I won"
            
    };
    private static String []playerHitSpeak =
    {
        ""
    };
    private static String []hitSpeak =
    {
        "Let me hit this card for my son.",
        "Let me hit another card.."
    };
    
    
    
    
    public static String whenWin(){
        return winSpeak[new Random().nextInt(winSpeak.length)];
    }
    public static String whenLose(){
        return lostSpeak[new Random().nextInt(lostSpeak.length)];
    }
    public static String whenPlayerHit(){
        return playerHitSpeak[new Random().nextInt(playerHitSpeak.length)];
    }
    public static String whenHit(){
        return hitSpeak[new Random().nextInt(hitSpeak.length)];
    }
}
