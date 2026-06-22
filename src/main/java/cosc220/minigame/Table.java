package main.java.cosc220.minigame;

import java.util.ArrayList;

public class Table {
    private static Deck deckOb = new Deck();
    private static ArrayList<Card> deck = deckOb.createDeck();
    private static Player player = new Player();
    private static ComputerPlayer computerPlayer = new ComputerPlayer();

    public static void startGame() {
        deckOb.suffle(deck);
        for (int i = 0; i < 10; i++) {
            player.addACardToPlayerHand(deckOb.deal(deck));
            computerPlayer.addACardToPlayerHand(deckOb.deal(deck));
        }
        computerPlayer.groupSuits();
        MainPile.setPile(deck);
    }

    public static ArrayList<Card> getPlayersHand(){
        return player.showPlayerHand();
    }

    public static ArrayList<Card> getCompHand(){
        return computerPlayer.showPlayerHand();
    }

    public static void discardFromHand(Card card){
        player.discardFromPlayerHand(card);
    }

    public static void addCardToHand(Card card){
        player.addACardToPlayerHand(card);
    }



    public static void makeComputerMove(){
        computerPlayer.computerMoves();
    }

    public static boolean deckIsEmpty() {
        return deck.isEmpty();
    }
}