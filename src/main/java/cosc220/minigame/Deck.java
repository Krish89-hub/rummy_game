package main.java.cosc220.minigame;


import java.util.ArrayList;
import java.util.Random;

public class Deck {
    private ArrayList<Card> deck;
    public Card card;

    public ArrayList<Card> createDeck() {
        this.deck = new ArrayList<Card>();
        for (Suit suit: Suit.values()) {
            for (Number number: Number.values()) {
                this.card = new Card(number, suit); 
                this.deck.add(this.card);
            }
        }
        return this.deck;
    }

    public void suffle(ArrayList<Card> deck){
        Random random = new Random();

        for (int i = deck.size() - 1; i > 0; i--){
            int index = random.nextInt(i + 1);

            Card firstCard = deck.get(index);
            Card secondCard = deck.get(i);

            deck.remove(firstCard);
            deck.add(index, secondCard);
            deck.remove(secondCard);
            deck.add(i, firstCard);
        }
    }

    public Card deal(ArrayList<Card> deck) {
        if (deck.isEmpty()) {
            return null;
        }
        else {
            return deck.remove(0);
        }
    }

}
