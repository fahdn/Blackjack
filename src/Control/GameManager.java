/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import static Control.PlayerType.DEALER;
import static Control.PlayerType.PLAYER;
import View.Game;
import View.MainFrame;
import View.MyDialog;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import sounds.GameSound;

/**
 *
 * @author USER
 */
public class GameManager {
    
    
    public static void main(String[] args) {
        new GameSound();
        //GameSound.playSong();
        
        
        new GameManager(new MainFrame());


        
    }

    public Game panel;
    public MainFrame frame;
    public static PlayerType getTurn() {
        return turn;
    }

    public static void setTurn(PlayerType turn) {
        GameManager.turn = turn;
    }
    
    private Dealer dealer;
    private Player player;
    
    private PlayerType winner;
    
    public int bet;
    
    public static PlayerType turn;

    public GameManager(MainFrame frame) {
        this.frame = frame;
        this.panel = frame.GamePanel;
        
        player = new Player(this);
        dealer = new Dealer(this);
        
        
        
        
        onInit();
        
        // this will handle all buttons
        handleButtonsClicks();
        
        
        
        
    }

    public PlayerType getWinner() {
        return winner;
    }

    public void setWinner(PlayerType winner) {
        this.winner = winner;
    }
    private void decideWinner() {
        if (player.getSum() > 0 && dealer.getSum() > 0){
            
            // check if they exceed the limit 
            if (player.getSum() > 21 ||  dealer.getSum() > 21){
                
                dealer.stand();
                player.stand();
                if (player.getSum() > 21 && dealer.getSum() > 21)
                    this.winner= PlayerType.NONE;
                else if (player.getSum() > 21 )
                    this.winner= PlayerType.DEALER;
                else if (dealer.getSum() > 21)
                    this.winner= PlayerType.PLAYER;
                
                announceWinner();
                
                
            }
            
            
            
        }
    }
    private void decideWinner(boolean finalRound) {
        if (player.getSum() > 0 && dealer.getSum() > 0){
            
            // final round
            if (finalRound){
                player.stand();
                dealer.stand();
                
                if (player.getSum() > 21 && dealer.getSum() > 21)
                    this.winner= PlayerType.NONE;
                else if (player.getSum() > 21 )
                    this.winner= PlayerType.DEALER;
                else if (dealer.getSum() > 21)
                    this.winner= PlayerType.PLAYER;
                else if (player.sum < dealer.sum)
                    this.winner= PlayerType.DEALER;
                else if (player.sum > dealer.sum)
                    this.winner= PlayerType.PLAYER;
                else
                    this.winner= PlayerType.NONE;
                
                
                
                

                
                announceWinner();
            }
            
            
        }
        
        
        
        
        
    }
    public void announceWinner(){
        if (this.winner != null){
            switch (this.winner) {
                case PLAYER:
                    GameSound.playYouWon();
                    panel.getLblDealerSay().setText(DealerSpeak.whenWin());
                    
                    player.setMoney(player.getMoney()+(getBet()*2));
                    break;
                case DEALER:
                    GameSound.playYouLost();
                    panel.getLblDealerSay().setText(DealerSpeak.whenLose());
                    break;
                case NONE:
                    player.setMoney(player.getMoney()+getBet());
                    GameSound.playDraw();
                    break;
                    
            }
            this.winner = null;
            setBet(0);
            onWinnerAnnounce();
            finishGame();
        }
        
    }

    public int getBet() {
        return bet;
    }
    public void onWinnerAnnounce(){
        panel.getBtPlayAgain().setVisible(true);
        panel.getBtCont().setVisible(false);
        panel.getBtHit().setVisible(false);
        panel.getBtStand().setVisible(false);
        
        
        
        
    }
    public void onPlayAgain(){
        panel.getBtPlayAgain().setVisible(false);
        panel.getBtCont().setVisible(false);
        panel.getBtHit().setVisible(true);
        panel.getBtStand().setVisible(true);
        panel.getLblDealerSay().setText("");
    }
    public void onDealerHit(){
        panel.getBtPlayAgain().setVisible(false);
        panel.getBtCont().setVisible(true);
        panel.getBtHit().setVisible(false);
        panel.getBtStand().setVisible(false);
        panel.getLblDealerSay().setText(DealerSpeak.whenHit());
        
        
        
        
    }
    public void onInit(){
        panel.getBtPlayAgain().setVisible(false);
        panel.getBtCont().setVisible(false);
        panel.getBtHit().setVisible(true);
        panel.getBtStand().setVisible(true);
    }
    public void onCont(){
        
        panel.getLblDealerSay().setText("");
        // Dealer decision
        boolean decision = dealer.getNextDecision();
        if (decision){
            dealer.decide();
            return;
        }else
            dealer.decideHelper(false);
        onInit();
        
    }
    
    
    public void playAgain(){
        player.clearCards();
        dealer.clearCards();
        onPlayAgain();
        turn = PlayerType.PLAYER;
        
    }
    
    
    public void finishGame(){
        if (player.getMoney() == 0){
            MyDialog d = new MyDialog("Game over!", "You lost!", this.frame);
            if (d.getReturnStatus() == MyDialog.RET_OK){
                d.dispose();
                frame.remove(this.panel);
                frame.add(this.frame.IntroPanel);
                frame.revalidate();
                frame.repaint();
            } else{
            }
            
            player.setMoney(100);
            
            
        }
        
    }
    public void setBet(int bet){
            this.bet = bet;
            panel.getLblBet().setText("Bet: "+this.bet+"$");
            
        
    }
    public void increaseBet(int amount){
        if (player.getMoney() > 0 && player.getMoney() >= amount){
            setBet(getBet()+amount);
            player.setMoney(player.getMoney()-amount);
            
            
            
        }
        
    }
    public void decreaseBet(int amount){
        // possible amounts
        if (getBet() > 0 && getBet() >= amount){
            setBet(getBet()-amount);
            player.setMoney(player.getMoney()+amount);
            
        }
        
    }
    
    public String formatMoney(int amount){
        return "";
    }

    private void handleButtonsClicks() {
        this.panel.getBtHit().addActionListener((e) -> {
            if (getBet() == 0){
                panel.getLblDealerSay().setText("You forgot to add bets!");
                return;
            }
            player.hit();
            decideWinner();
            
            panel.getLblDealerSay().setText(DealerSpeak.whenPlayerHit());
            
            
            
            dealer.decide();
            
            decideWinner();
            
            
        });
        this.panel.getBtStand().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (player.getSum() == 0){
                    panel.getLblDealerSay().setText("You should hit some!");
                    return;
                }
                if (getBet() == 0){
                    panel.getLblDealerSay().setText("You forgot to add bets!");
                    return;
                }
                player.stand();
                
                dealer.decide();
                
                decideWinner(true);
            }
        });
        this.panel.getBtCont().addActionListener((e) -> {
            
            onCont();
                
        });
        this.panel.getBtPlayAgain().addActionListener((e) -> {
            playAgain();
                
        });
        this.panel.getBt_increase_100Dollars().addActionListener((e) -> {
            increaseBet(100);
                
        });
        this.panel.getBt_increase_50Dollars().addActionListener((e) -> {
            increaseBet(50);
                
        });
        this.panel.getBt_increase_5KDollars().addActionListener((e) -> {
            increaseBet(5000);
                
        });
        this.panel.getBt_decrease_100Dollars().addActionListener((e) -> {
            decreaseBet(100);
                
        });
        this.panel.getBt_decrease_50Dollars().addActionListener((e) -> {
            decreaseBet(50);
                
        });
        this.panel.getBt_decrease_5KDollars().addActionListener((e) -> {
            decreaseBet(5000);
                
        });
    }
    
    
}
