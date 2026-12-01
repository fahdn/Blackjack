/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import View.Game;
import View.MainFrame;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.JPanel;

/**
 *
 * @author USER
 */
public class Dealer implements Blackjacker {
    private GameManager game;
    private ArrayList<Card> cards;
    public int sum;
    
    
    private boolean nextDecision;

    public boolean getNextDecision(){
        return this.nextDecision;
    }
    
    private Game panel;
    public Dealer(GameManager game) {
        
        this.game=game;
        clearCards();
        
        
    }

    @Override
    public int getMoney() {
        return 0;
    }
    @Override
    public void hit() {
        game.panel.setDealerCount((short)(-1));
        // REVEAL THE LAST ONE
        showLastCard();
        
        int value = new Random().nextInt(11)+1;
        if (value == 11 || value == 1){
            if ((11+sum) > 21)
                value =1;
            else
                value =11;
        }
        game.panel.addCardToPanel(game.panel.getPanelDealer(), value);
        setSum(sum+value);
        cards.add(new Card(value));
        
        // Hide it
        hideLastCard();
        
        GameManager.setTurn(PlayerType.PLAYER);
        
        
    }

    @Override
    public void stand() {
        // REVEAL THE LAST ONE
        showLastCard();
        game.panel.setDealerCount((short)(sum));
        this.nextDecision = false;
        
            
    }

    @Override
    public void doubleMoney() {
    }
    
    private void setLastCardVisible(boolean state){
        Game panel = game.panel;
        if (cards.size()>0){
            if (state)
                game.panel.setCardIcon(game.panel.getPanelDealer(), -1, cards.get(cards.size()-1).number);
            else
                game.panel.setCardIcon(game.panel.getPanelDealer(), -1, 0);
            
        }
    }
    
    public void hideLastCard(){
        setLastCardVisible(false);
    }
    public void showLastCard(){
        setLastCardVisible(true);
    }
    
    public void decide(){
        decideHelper(true);
    }
    public void decideHelper(boolean tryAgain){
        
        int []stopAtCard = {18, 19, 20, 21};
        if (!tryAgain){
            this.nextDecision= false;
            return;
        }
        
        if (this.sum < stopAtCard[new Random().nextInt(stopAtCard.length)]) {
            hit();
            game.onDealerHit();
        } else{
            this.nextDecision= false;
            return;
        }
        
        this.nextDecision= new Random().nextBoolean();
        
        
        
        
    }
    
    public void clearCards(){
        game.panel.removeCardFromDealer();
        cards = new ArrayList<>();
        setSum(0);
        hit();
    }

    public int getSum() {
        return sum;
    }

    public void setSum(int sum) {
        this.sum = sum;
    }
    
    
    
    
    
}
