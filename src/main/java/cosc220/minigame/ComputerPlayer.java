package main.java.cosc220.minigame;

import java.util.ArrayList;
// import java.util.Arrays;

public class ComputerPlayer extends Player {

    // private Hand playersHand;
    // private static ArrayList<ArrayList<Card>> sortedHand = new ArrayList<ArrayList<Card>>();
    private ArrayList<ArrayList<Card>> sortedHand;

    public ComputerPlayer() {
        this.playersHand = new Hand();
        this.sortedHand = new ArrayList<ArrayList<Card>>();
    }

    public void groupSuits(){
        for(Suit suit: Suit.values()){
            ArrayList<Card> groupSuits = new ArrayList<Card>();
            for(Card card: this.showPlayerHand()){
                if(card.getSuit() == suit){
                    groupSuits.add(card);
                }
            }
            this.sortedHand.add(groupSuits);
        }
        this.sortedHand.add(new ArrayList<Card>());
    }

    public void computerMoves() {
        this.drawBestCard();

        this.sortTheGroups();

        this.checkCompWin();

        this.dropWeakCard();
        // DroppedCards.addToDroppedCards(droppedCard);
    
        this.AddNewCardToGroup();
        // AddNewCardToGroup();

        this.updatePlayersHand();

    }

    private void checkCompWin(){
        ArrayList<String> winningCards = new ArrayList<String>();
        int found = 1;
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < this.sortedHand.get(i).size()-1; j++){
                if(this.sortedHand.get(i).get(j).getNumber().getNum() == (this.sortedHand.get(i).get(j+1).getNumber().getNum()-1)){
                    found++;
                    winningCards.add(this.sortedHand.get(i).get(j).description());
                    if(found == 3){
                        winningCards.add(this.sortedHand.get(i).get(j+1).description());
                        winningCards.add(0, "Computer has won!");
                        Main.updateChatBoxSystem(winningCards);
                        break;
                    }
                }else{
                    winningCards.clear();
                    found = 1;
                }
            }
        }
    }

    public void dropWeakCard(){
        int groupIndex = 0;
        int cardPos = 0;
        int diff = 0;
        int tempDiff = 0;

        for(int i = 0; i < 4; i++){
            for(int j = 0; j < this.sortedHand.get(i).size()-1; i++){
                tempDiff = this.sortedHand.get(i).get(j+1).getNumber().getNum() - this.sortedHand.get(i).get(j).getNumber().getNum();
                if(tempDiff > diff){
                    groupIndex = i;
                    cardPos = j+1;
                    diff = tempDiff;
                }
            }           
        }
        DroppedCards.addToDroppedCards(this.sortedHand.get(groupIndex).remove(cardPos));
    }

    public void AddNewCardToGroup(){
        Card card = this.sortedHand.get(4).remove(0);
        if(card.getSuit().equals(Suit.spades)){
            this.sortedHand.get(0).add(card);
        }else if(card.getSuit().equals(Suit.club)){
            this.sortedHand.get(1).add(card);
        }else if(card.getSuit().equals(Suit.diamond)){
            this.sortedHand.get(2).add(card);
        }else if(card.getSuit().equals(Suit.heart)){
            this.sortedHand.get(3).add(card);
        }else{
            Main.updateChatBoxSystem(new ArrayList<String>(){{ add("A Fetal Error:"); add("Card suit can't be reconized");}});
        }
    }

    private void drawBestCard() {
        try{
            Card droppedCard = DroppedCards.showTopDoppedCard();
            boolean match = false;
            for (ArrayList<Card> suitGrouped: this.sortedHand) {
                for(Card card: suitGrouped){
                    if(card.getSuit() == droppedCard.getSuit()){
                        if((card.getNumber().getNum() + 1 == droppedCard.getNumber().getNum()) || (card.getNumber().getNum() - 1 == droppedCard.getNumber().getNum())) {
                            this.sortedHand.get(4).add(DroppedCards.drawFromDroppedCards());
                            String mess = this.sortedHand.get(4).get(0).description();
                            Main.updateChatBoxSystem(new ArrayList<String>(){{ add("Computer picked the " + mess);}});
                            //Main.updateChatBoxSystem("Computer picked the " + this.sortedHand.get(4).get(0).description());
                            match = true;
                            break;
                        }
                    }
                }
            }
            if(!match) {
                this.sortedHand.get(4).add(MainPile.Draw());
                Main.updateChatBoxSystem(new ArrayList<String>(){{ add("Computer picked a card from the deck pile!");}});
                // Main.updateChatBoxSystem("Computer picked a card from the deck pile!");
            }
        }catch(Exception e){
            System.out.println("Tried to access from an empty Discarded Pile.");
            this.sortedHand.get(4).add(MainPile.Draw());
            Main.updateChatBoxSystem(new ArrayList<String>(){{ add("Computer picked a card from the deck pile!");}});

            //Main.updateChatBoxSystem("Computer picked a card from the deck pile!");

        }
    }

    // private ArrayList<ArrayList<Card>> sortTheGroups(ArrayList<ArrayList<Card>> sortedHand){
    private void sortTheGroups(){
        // ArrayList<ArrayList<Card>> groupedSuit = sortedHand;
        for(int i = 0; i < 4; i++){
            boolean swap = true;
            while (swap){
                swap = false;
                for (int j = 0; j < this.sortedHand.get(i).size() - 1; j++) {
                    if(this.sortedHand.get(i).get(j).compareTo(this.sortedHand.get(i).get(j+1)) == 1) {
                        //Card swapCard = sortedHand.get(i).get(j);
                        // sortedHand.get(i).get(j) = sortedHand.get(i).get(j+1);
                        Card cardToSwap = this.sortedHand.get(i).remove(j+1);
                        this.sortedHand.get(i).add(j, cardToSwap);
                        // this.sortedHand.get(i).add(j, this.sortedHand.get(i).get(j+1));
                        // this.sortedHand.get(i).remove(j+2);
                        swap = true;
                    }
                }
            }
        }
        // return groupedSuit;
    }

    // private void updatePlayersHand(ArrayList<ArrayList<Card>> sortedGroup) {
    private void updatePlayersHand() {
        this.clearPlayerHand();
        for(ArrayList<Card> group : this.sortedHand) {
            for(Card card : group){
                this.addACardToPlayerHand(card);
            }
        }
    }


}


