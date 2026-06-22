package main.java.cosc220.minigame;


import java.util.ArrayList;

public class DroppedCards {  
    private static ArrayList<Card> droppedCards = new ArrayList<Card>();
    // private static ArrayList<Integer> dro = new ArrayList<Integer>();

    public static void moveToMainPile() {
        for (int i = 1; i < droppedCards.size(); i++) {
            MainPile.AddACard(droppedCards.remove(i));
        }
    }

    public static void addToDroppedCards(Card card){
        droppedCards.add(0, card);
    }

    public static Card drawFromDroppedCards(){
        return droppedCards.remove(0);
    }

    public static Card showTopDoppedCard() {
        return droppedCards.get(0);
    }

    public static ArrayList<Card> getDroppedCards() {
        return droppedCards;
    }

    
    
}
