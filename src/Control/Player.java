package Control;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import View.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.JPanel;





/**
 *
 * @author USER
 */
public class Player implements Blackjacker{
    private GameManager game;
    private MainFrame frame;
    private ArrayList<Card> cards;
    public int sum;
    private int money;

    public Player(GameManager game) {
        cards = new ArrayList<>();
        this.game = game;
        
        this.sum = 0;
        
        setMoney(200);
        
        
        
        
        
        
    }
    

    
    @Override
    public int getMoney() {
        return this.money;
    }
    

    @Override
    public void hit() { 
        game.panel.setPlayerCount((short)(sum));
        // REVEAL THE LAST ONE
        showLastCard();
        
        int value = new Random().nextInt(11)+1;
        if (value == 11 || value == 1){
            if ((11+sum) > 21)
                value =1;
            else
                value =11;
        }
        
        
        game.panel.addCardToPanel(game.panel.getPanelPlayer(), value);
        GameManager.setTurn(PlayerType.DEALER);
        cards.add(new Card(value));
        sum += value;
        
        game.panel.setPlayerCount((short)(sum));
    }

    @Override
    public void stand() {
        // REVEAL THE LAST ONE
        setSum(sum);
        showLastCard();
        
        
        
    }

    @Override
    public void doubleMoney() {
    }
    
    
    public void addMoney(int amount){
        this.money += amount;
        
    }
    private void setLastCardVisible(boolean state){
        Game panel = game.panel;
        if (!cards.isEmpty()){
            if (state)
                panel.setCardIcon(panel.getPanelPlayer(), -1, cards.get(cards.size()-1).number);
            else{
                panel.setCardIcon(panel.getPanelPlayer(), -1, 0);
            }
            
        }
    }
    
    public void hideLastCard(){
        setLastCardVisible(false);
    }
    public void showLastCard(){
        setLastCardVisible(true);
    }
    
    public void clearCards(){
        game.panel.removeCardFromPlayer();
        cards = new ArrayList<>();
        setSum(0);
    }

    public int getSum() {
        return sum;
    }

    public void setSum(int sum) {
        this.sum = sum;
        game.panel.setPlayerCount((short)(sum));
    }
    
    public void  setMoney(int money) {
        if (money >= 0)
            this.money = money;
        else
            this.money = 0;
        
        game.panel.getLblMoney().setText("Money: "+this.money+"$");
    }
    
    
}
