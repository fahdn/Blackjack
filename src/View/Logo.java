package View;



import View.Game;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class Logo extends JLabel {
    
    private static int width =  (int) (300*1.5);
    private static int height = (int) (200*1.5);

    @Override
    public void setIcon(Icon icon) {
        super.setIcon(icon);
        
        try {
            changeIcon(icon);
            //System.out.println(icon.toString());
        } catch (Exception e) {
        }
    }
    
    
    
    
    
    public void changeIcon(Icon icon) {
        String path = icon.toString().substring(6);
        
        ImageIcon img = null;
        BufferedImage myPicture = null;
        
        try {
            myPicture = ImageIO.read(new File(path));
            try {
            
            Image newImage = myPicture.getScaledInstance(width, height, Image.SCALE_DEFAULT);
            
            
            img = new ImageIcon(newImage);
            setIcon(img);
            
            } catch (Exception ex) {
                Logger.getLogger(Game.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (Exception e) {
        }
        
        
        
        
        
    }
}
