package main.java.cosc220.minigame;


import java.util.ArrayList;

public class Player {

    protected Hand playersHand;

    public Player() {
        this.playersHand = new Hand();
    }

    public ArrayList<Card> showPlayerHand() {
        return this.playersHand.showHand();
    }

    public void addACardToPlayerHand(Card card) {
        this.playersHand.AddACardToHand(card);
    }

    public void discardFromPlayerHand(Card card) {
        this.playersHand.droppedFromHand(card);
    }

    public void clearPlayerHand(){
        this.playersHand.clearFromHand();
    }
    
}
