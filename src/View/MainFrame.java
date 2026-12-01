package View;


import Control.GameManager;
import Control.Player;
import View.MyDialog;
import View.Game;
import View.Tutorial;
import View.Intro;
import java.awt.Dimension;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JPanel;
import sounds.GameSound;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class MainFrame extends JFrame {
    
    public Intro IntroPanel;
    public Tutorial TutorialPanel;
    public Game GamePanel;

    public MainFrame() throws HeadlessException {
        
        this.IntroPanel = new Intro();
        this.TutorialPanel = new Tutorial();
        this.GamePanel = new Game();
        this.IntroPanel.getBtPlay().addActionListener((e) -> {
            this.remove(IntroPanel);
            this.add(GamePanel);
            this.revalidate();
            this.repaint();
            
            
            
        });
        this.IntroPanel.getBtTutor().addActionListener((e) -> {
            this.remove(IntroPanel);
            this.add(TutorialPanel);
            this.revalidate();
            this.repaint();
            
            
            
        });
        this.IntroPanel.getBtQuit().addActionListener((e) -> {
            this.dispose();
            
            
            
            
        });
        
        
        
        this.GamePanel.getBtBack().addActionListener((e) -> {
            
            MyDialog d = new MyDialog("Are you sure you want to return to main screen?", this);
            JFrame frame = this;
            if (d.getReturnStatus() == MyDialog.RET_OK){
                d.dispose();
                frame.remove(GamePanel);
                frame.add(IntroPanel);
                frame.revalidate();
                frame.repaint();
            }
                
        });
        this.TutorialPanel.getBtBack().addActionListener((e) -> {
                this.remove(TutorialPanel);
                this.add(IntroPanel);
                this.revalidate();
                this.repaint();
        });
        
        
        
        setSize(new Dimension(900, 700));
        
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        
        
        
        add(IntroPanel);
        setVisible(true);
       // this.setExtendedState(MAXIMIZED_BOTH);
        
        
        
    }
    
    
    
    
    
    
}
