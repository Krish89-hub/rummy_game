package main.java.cosc220.minigame;


import java.util.ArrayList;

public class MainPile {
    private static ArrayList<Card> pile = new ArrayList<Card>();
    
    public static Card Draw(){
        return pile.remove(0);
    }

    public static void AddACard(Card card) {
        pile.add(card);
    }

    public static ArrayList<Card> getPile(){
        return pile;
    }

    public static void setPile(ArrayList<Card> deck){
        pile = deck;
    }
}
