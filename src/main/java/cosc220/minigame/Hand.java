package main.java.cosc220.minigame;

import java.util.ArrayList;

public class Hand {
    private ArrayList<Card> hand;
    
    // public Hand() {
    //     this.hand = new ArrayList<Card>();
    // }
    public Hand() {
        this.hand = new ArrayList<Card>();
    }

    public ArrayList<Card> showHand() {
        return this.hand;
    }    

    public Card getHandCardAtIndex(int i) {
        return this.hand.get(i);
    }

    public void AddACardToHand(Card card) {
        this.hand.add(card);
    }

    public void droppedFromHand(Card card){
        DroppedCards.addToDroppedCards(card);
        this.hand.remove(card);
    }

    // public void setHand(ArrayList<Card>)

    public void removeFromHand(Card card){
        this.hand.remove(card);
    }

    public void clearFromHand(){
        this.hand.clear();
    }

    public void sortHand(){
        boolean swap = true;
        while(swap){
            swap = false;
            for(int i = 0; i < this.showHand().size()-1; i++){
                if(this.hand.get(i).compareTo(this.hand.get(i+1)) == 1){
                    Card card = this.hand.remove(i+1);
                    this.hand.add(i, card);
                    swap = true;
                }
            }
        }
    }

    public boolean checkWinningThreeCards(){
        this.sortHand();
        int found = 1;
        for(int i = 0; i < this.showHand().size()-1; i++){
            if(this.showHand().get(i).compareTo(this.hand.get(i+1)) == -1 &&
                this.showHand().get(i).getSuit() == this.showHand().get(i+1).getSuit()){
                found++;
            }
        }
        if(found == 3){
            return true;
        }
        return false;
    }
}
