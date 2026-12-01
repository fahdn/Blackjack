package View;


import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.BoundedRangeModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.WindowConstants;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */

/**
 *
 * @author USER
 */
public class Game extends javax.swing.JPanel {

    /**
     * Creates new form Tutorial
     */
    public Game() {
        scroll1 = new JScrollBar();
        scroll1.setOrientation(JScrollBar.HORIZONTAL);
        initComponents();
        
        
        
        
        scroll1.setOpaque(true);
        scroll1.setForeground(Color.green);
        scroll1.setBackground(Color.white);
        
        
        
    }

    public JButton getBtBack() {
        return btBack;
    }
    static String  aSymbol = "A";
    static String []tenPrefixSymbol = {"Q", "K", "J", "A", "10"};
    static String []symbolSuffix = {"C", "D", "H", "S"};
    
    public ArrayList<CardLabel> dealerCards;
    public ArrayList<CardLabel> playerCards;
    public void addCardToPanel(JPanel panel, int number){
        CardLabel card = new CardLabel();
        
        
        card.setIcon(new javax.swing.ImageIcon(getClass().getResource("/cards/"+getCardPath(number)+".png")));
        // jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/cards/6S.png"))); // NOI18N
        
        card.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        card.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        panel.add(card);
        
        
        
        
        
    }

    public JLabel getLblBet() {
        return lblBet;
    }

    public JButton getBt_decrease_100Dollars() {
        return bt_decrease_100Dollars;
    }

    public JButton getBt_decrease_50Dollars() {
        return bt_decrease_50Dollars;
    }

    public JButton getBt_decrease_5KDollars() {
        return bt_decrease_5KDollars;
    }

    public JButton getBt_increase_100Dollars() {
        return bt_increase_100Dollars;
    }

    public JButton getBt_increase_50Dollars() {
        return bt_increase_50Dollars;
    }

    public JButton getBt_increase_5KDollars() {
        return bt_increase_5KDollars;
    }

    public JLabel getLblMoney() {
        return lblMoney;
    }

    public JLabel getLblDealerSay() {
        return lblDealerSay;
    }

    public void setDealerCount(short count) {
        if (count == -1)
            dealerCount.setText("Dealer = ?");
        else
            dealerCount.setText("Dealer = "+count);
    }

    public void setPlayerCount(short count) {
        if (count == -1)
            playerCount.setText("Player = ?");
        else
            playerCount.setText("Player = "+count);
    }

    public JButton getBtPlayAgain() {
        return btPlayAgain;
    }
    
    public void removeCardToPanel(JPanel panel, int index){
        if (index == -1){
            panel.remove(panel.getComponentCount()-1);
        } else{
            panel.remove(index);        
        }
    }
    
    public void removeCardFromDealer(){
        panelDealer.removeAll();
        validate();
        repaint();
    }
    public void removeCardFromPlayer(){
        panelPlayer.removeAll();
        validate();
        repaint();
    }
    
    public void setCardIcon(JPanel panel, int index, int number){
        CardLabel card = null;
        if (index == -1){
           card = (CardLabel)(panel.getComponent(panel.getComponentCount()-1));
            
            
        } else{      
           card = (CardLabel)(panel.getComponent(index));
        }
        card.setIcon(new javax.swing.ImageIcon(getClass().getResource("/cards/"+getCardPath(number)+".png")));
        
    }

    public JPanel getPanelDealer() {
        return this.panelDealer;
    }

    public JPanel getPanelPlayer() {
        return this.panelPlayer;
    }
    
    public String getCardPath(int number){
        // Generate card randomly
        if (number == -1){
            number = new Random().nextInt(11)+1;
        }
        
        // Processing Prefix
        String path = "";
        
        if (number == 1 || number == 11)
            path += aSymbol;
        else if (number == 10){
            path += tenPrefixSymbol[new Random().nextInt(5)];
        } else {
            path += number;
        }
        
        
        
        // Processing Suffix
        path += symbolSuffix[new Random().nextInt(4)];
        
        if (number == 0)
            path = "blank";
        
        
        
        return path;
        
        
    }

    public JButton getBtCont() {
        return btCont;
    }

    public void setBtCont(JButton btCont) {
        this.btCont = btCont;
    }

    public JButton getBtHit() {
        return btHit;
    }

    public void setBtHit(JButton btHit) {
        this.btHit = btHit;
    }

    public JButton getBtStand() {
        return btStand;
    }

    public void setBtStand(JButton btStand) {
        this.btStand = btStand;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel11 = new javax.swing.JPanel();
        lblDealerSay = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        dealerCount = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        panelDealer = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        playerCount = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        panelPlayer = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        btPlayAgain = new MyButton();
        btCont = new MyButton();
        btHit = new MyButton();
        btStand = new MyButton();
        btBack = new MyButton();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        bt_increase_50Dollars = new MyButton();
        bt_decrease_50Dollars = new MyButton();
        jLabel16 = new MyLabel();
        jPanel9 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        bt_increase_100Dollars = new MyButton();
        bt_decrease_100Dollars = new MyButton();
        jLabel17 = new MyLabel();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        bt_increase_5KDollars = new MyButton();
        bt_decrease_5KDollars = new MyButton();
        jLabel15 = new MyLabel();
        lblBet = new MyLabel();
        lblMoney = new MyLabel();
        jLabel1 = new javax.swing.JLabel();

        setPreferredSize(new java.awt.Dimension(900, 500));
        setLayout(new java.awt.BorderLayout());

        jPanel11.setBackground(new java.awt.Color(0, 0, 0));
        jPanel11.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 1, 1, 1));
        jPanel11.setLayout(new java.awt.BorderLayout());

        lblDealerSay.setBackground(new java.awt.Color(0, 0, 0));
        lblDealerSay.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblDealerSay.setForeground(new java.awt.Color(255, 255, 255));
        lblDealerSay.setIcon(new javax.swing.ImageIcon(getClass().getResource("/others/dealer.png"))); // NOI18N
        lblDealerSay.setText("Hey, what's up? do you want to gamble?");
        lblDealerSay.setIconTextGap(1);
        lblDealerSay.setOpaque(true);
        jPanel11.add(lblDealerSay, java.awt.BorderLayout.PAGE_START);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setLayout(new java.awt.GridLayout(2, 1, 5, 5));

        jPanel3.setLayout(new java.awt.BorderLayout());

        dealerCount.setBackground(new java.awt.Color(0, 204, 0));
        dealerCount.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        dealerCount.setForeground(new java.awt.Color(255, 255, 255));
        dealerCount.setText("Dealer = ?");
        dealerCount.setOpaque(true);
        jPanel3.add(dealerCount, java.awt.BorderLayout.NORTH);

        jScrollPane2.setBackground(new java.awt.Color(102, 153, 0));
        jScrollPane2.setBorder(null);
        jScrollPane2.setFocusable(false);

        panelDealer.setBackground(new java.awt.Color(0, 204, 0));
        panelDealer.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEADING));
        jScrollPane2.setViewportView(panelDealer);

        jPanel3.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel3);

        jPanel4.setBackground(new java.awt.Color(0, 204, 0));
        jPanel4.setLayout(new java.awt.BorderLayout());

        playerCount.setBackground(new java.awt.Color(0, 204, 0));
        playerCount.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        playerCount.setForeground(new java.awt.Color(255, 255, 255));
        playerCount.setText("Player = ?");
        playerCount.setOpaque(true);
        jPanel4.add(playerCount, java.awt.BorderLayout.NORTH);

        jScrollPane1.setBackground(new java.awt.Color(102, 153, 0));
        jScrollPane1.setBorder(null);
        jScrollPane1.setFocusable(false);

        panelPlayer.setBackground(new java.awt.Color(0, 204, 0));
        panelPlayer.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEADING));
        jScrollPane1.setViewportView(panelPlayer);

        jPanel4.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel4);

        jPanel11.add(jPanel1, java.awt.BorderLayout.CENTER);

        add(jPanel11, java.awt.BorderLayout.CENTER);

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));
        jPanel2.setPreferredSize(new java.awt.Dimension(200, 100));
        jPanel2.setLayout(new java.awt.GridLayout(10, 1, 5, 5));

        btPlayAgain.setText("Play Again");
        btPlayAgain.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.add(btPlayAgain);

        btCont.setText("Continue");
        btCont.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.add(btCont);

        btHit.setText("Hit");
        btHit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.add(btHit);

        btStand.setText("Stand");
        btStand.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.add(btStand);

        btBack.setText("Back");
        btBack.setBorder(null);
        btBack.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.add(btBack);

        jPanel7.setLayout(new java.awt.BorderLayout());

        jPanel8.setBackground(new java.awt.Color(0, 0, 0));
        jPanel8.setPreferredSize(new java.awt.Dimension(50, 100));
        jPanel8.setLayout(new java.awt.GridLayout(2, 1));

        bt_increase_50Dollars.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        bt_increase_50Dollars.setForeground(new java.awt.Color(102, 255, 51));
        bt_increase_50Dollars.setText("+");
        bt_increase_50Dollars.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        bt_increase_50Dollars.setOpaque(true);
        jPanel8.add(bt_increase_50Dollars);

        bt_decrease_50Dollars.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        bt_decrease_50Dollars.setForeground(new java.awt.Color(255, 0, 0));
        bt_decrease_50Dollars.setText("-");
        bt_decrease_50Dollars.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel8.add(bt_decrease_50Dollars);

        jPanel7.add(jPanel8, java.awt.BorderLayout.EAST);

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setText("50$");
        jPanel7.add(jLabel16, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel7);

        jPanel9.setLayout(new java.awt.BorderLayout());

        jPanel10.setBackground(new java.awt.Color(0, 0, 0));
        jPanel10.setPreferredSize(new java.awt.Dimension(50, 100));
        jPanel10.setLayout(new java.awt.GridLayout(2, 1));

        bt_increase_100Dollars.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        bt_increase_100Dollars.setForeground(new java.awt.Color(102, 255, 51));
        bt_increase_100Dollars.setText("+");
        bt_increase_100Dollars.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        bt_increase_100Dollars.setOpaque(true);
        jPanel10.add(bt_increase_100Dollars);

        bt_decrease_100Dollars.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        bt_decrease_100Dollars.setForeground(new java.awt.Color(255, 0, 0));
        bt_decrease_100Dollars.setText("-");
        bt_decrease_100Dollars.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel10.add(bt_decrease_100Dollars);

        jPanel9.add(jPanel10, java.awt.BorderLayout.EAST);

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel17.setText("100$");
        jPanel9.add(jLabel17, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel9);

        jPanel5.setLayout(new java.awt.BorderLayout());

        jPanel6.setBackground(new java.awt.Color(0, 0, 0));
        jPanel6.setPreferredSize(new java.awt.Dimension(50, 100));
        jPanel6.setLayout(new java.awt.GridLayout(2, 1));

        bt_increase_5KDollars.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        bt_increase_5KDollars.setForeground(new java.awt.Color(102, 255, 51));
        bt_increase_5KDollars.setText("+");
        bt_increase_5KDollars.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        bt_increase_5KDollars.setOpaque(true);
        jPanel6.add(bt_increase_5KDollars);

        bt_decrease_5KDollars.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        bt_decrease_5KDollars.setForeground(new java.awt.Color(255, 0, 0));
        bt_decrease_5KDollars.setText("-");
        bt_decrease_5KDollars.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel6.add(bt_decrease_5KDollars);

        jPanel5.add(jPanel6, java.awt.BorderLayout.EAST);

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setText("5K$");
        jPanel5.add(jLabel15, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel5);

        lblBet.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblBet.setForeground(new java.awt.Color(0, 204, 0));
        lblBet.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblBet.setText("Bet: 0$");
        jPanel2.add(lblBet);

        lblMoney.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblMoney.setForeground(new java.awt.Color(0, 204, 0));
        lblMoney.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblMoney.setText("Money: 5K $");
        jPanel2.add(lblMoney);

        add(jPanel2, java.awt.BorderLayout.WEST);

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Gameplay");
        jLabel1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(255, 255, 255)));
        jLabel1.setOpaque(true);
        add(jLabel1, java.awt.BorderLayout.PAGE_START);
    }// </editor-fold>//GEN-END:initComponents

    
    

    private javax.swing.JScrollBar scroll1;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btBack;
    private javax.swing.JButton btCont;
    private javax.swing.JButton btHit;
    private javax.swing.JButton btPlayAgain;
    private javax.swing.JButton btStand;
    private javax.swing.JButton bt_decrease_100Dollars;
    private javax.swing.JButton bt_decrease_50Dollars;
    private javax.swing.JButton bt_decrease_5KDollars;
    private javax.swing.JButton bt_increase_100Dollars;
    private javax.swing.JButton bt_increase_50Dollars;
    private javax.swing.JButton bt_increase_5KDollars;
    private javax.swing.JLabel dealerCount;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblBet;
    private javax.swing.JLabel lblDealerSay;
    private javax.swing.JLabel lblMoney;
    private javax.swing.JPanel panelDealer;
    private javax.swing.JPanel panelPlayer;
    private javax.swing.JLabel playerCount;
    // End of variables declaration//GEN-END:variables
}
