package main.java.cosc220.minigame;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Random;

public class Main {

    // private static Table table = new Table();
    
    // private static Deck deckOb = new Deck();
    // private static ArrayList<Card> deck = deckOb.createDeck();
    // private static Player player = new Player();
    // private static ComputerPlayer computerPlayer = new ComputerPlayer();
    // private static MainPile mainPile

    private static JPanel theScreen = new JPanel(new GridBagLayout());

    private static JPanel tablePanel = new JPanel(new GridBagLayout());
    private static JPanel opponentContainer = new JPanel();
    private static JPanel pilePanel = new JPanel(new GridBagLayout());
    private static JPanel playersContainer = new JPanel();


    private static JPanel functPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

    // private static JPanel checkboxPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
    private static JPanel checkboxPanel = new JPanel();
    private static JCheckBox[] handOptions = new JCheckBox[Table.getPlayersHand().size()];

    private static boolean turn;

    // private static JPanel buttonPanel = new JPanel();

    private static JButton dropButton = new JButton("Drop");
    private static JLabel pickLabel = new JLabel("Pick from:");
    private static JButton deckButton = new JButton("Deck Pile");
    private static JButton droppedButton = new JButton("Discared Pile");
    private static JButton helpButton = new JButton("Help!");
    private static JButton mainManuButton = new JButton("Main Manu");

    // private static JPanel chatContainer = new JPanel();
    private static JPanel chatBoxContainer = new JPanel(new BorderLayout());
    private static JPanel chatBoxPanel = new JPanel();
    // private static JScrollPane scrollPane = new JScrollPane(chatBoxPanel, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
    private static ArrayList<JLabel> playerMessageText = new ArrayList<JLabel>();


    public static void main(String[] args) {
        // Table.startGame();
        // deckOb.suffle(deck);
        // for (int i = 0; i < 10; i++) {
        //     player.addACardToPlayerHand(deckOb.deal(deck));
        //     computerPlayer.addACardToPlayerHand(deckOb.deal(deck));
        // }
        // computerPlayer.groupSuits();
        // MainPile.setPile(deck);

        Table.startGame();


        JFrame frame = new JFrame("Rummy");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        

        // theScreen = new JPanel(new GridBagLayout());
        theScreen.setBackground(new Color(31, 37, 54));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;

        // tablePanel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.BOTH;
        // tablePanel.setBorder(new LineBorder(Color.RED, 2));

        chatBoxContainer.setBackground(new Color(31, 37, 54));
        chatBoxContainer.setPreferredSize(new Dimension(300, 800));
        chatBoxPanel.setBackground(new Color(31, 37, 54));
        chatBoxPanel.setLayout(new BoxLayout(chatBoxPanel, BoxLayout.Y_AXIS));
        chatBoxContainer.setBorder(new LineBorder(Color.YELLOW, 2));
        chatBoxContainer.add(chatBoxPanel, BorderLayout.SOUTH);
        updateChatBoxSystem(new ArrayList<String>(){{ add("Updates: ");}});
        // updateChatBoxSystem("Updates: ");

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        gbc.weighty = 0;
        theScreen.add(chatBoxContainer, gbc);
        // scrollPane = new JScrollPane(chatBoxContainer, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        // chatBoxContainer.add(scrollPane);

        opponentContainer.setBackground(new Color(31, 37, 54));
        displayOpponentCards();

        pilePanel.setBackground(new Color(31, 37, 54));
        displayMainNDroppedPile();

        playersContainer.setBackground(new Color(31, 37, 54));
        displayPlayersNewCards();

        c.gridx = 0;
        c.gridy = 0;
        tablePanel.add(opponentContainer, c);

        c.gridx = 0;
        c.gridy = 1;
        c.gridheight = 3;
        c.weighty = 1;
        c.weightx = 1;
        tablePanel.add(pilePanel, c);

        c.gridx = 0;
        c.gridy = 4;
        c.gridheight = 0;
        c.weightx = 0;
        c.weighty = 0;
        tablePanel.add(playersContainer, c);

        tablePanel.setMinimumSize(new Dimension(tablePanel.getWidth(), tablePanel.getHeight()));

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0;
        gbc.weighty = 1;
        tablePanel.setMinimumSize(new Dimension(tablePanel.getWidth(), tablePanel.getHeight()));
        theScreen.add(tablePanel, gbc);

        //checkboxPanel.setPreferredSize(new Dimension(100, tablePanel.getHeight()));

        checkboxPanel.setLayout(new BoxLayout(checkboxPanel, BoxLayout.Y_AXIS));
        checkboxPanel.setBackground(new Color(31, 37, 54));
        // checkboxPanel.setBorder(new LineBorder(Color.BLUE, 2));
        updateCheckboxes();

        functPanel.setBackground(new Color(31, 37, 54));
        functPanel.add(checkboxPanel);

        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.weighty = 1;

        theScreen.add(functPanel, gbc);

        dropButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                Hand cardSelected = new Hand();
                for(int i = 0; i < handOptions.length; i++){
                    if(handOptions[i].isSelected()){
                        cardSelected.AddACardToHand(Table.getPlayersHand().get(i));
                    }
                }
                if(cardSelected.showHand().size() == 1 || cardSelected.checkWinningThreeCards()){
                    if(cardSelected.showHand().size() == 1){
                        updateChatBoxSystem(new ArrayList<String>(){{add("You have dropped: "); add(cardSelected.showHand().get(0).description());}});
                        // updateChatBoxSystem("You have dropped: \n"  + cardSelected.showHand().get(0).description());
                        DroppedCards.addToDroppedCards(cardSelected.showHand().get(0));
                        Table.discardFromHand(cardSelected.showHand().get(0));
                        
                    }else {
                        ArrayList<String> winningCards = new ArrayList<String>();
                        for(Card card: cardSelected.showHand()){
                            winningCards.add(card.description());
                            Table.discardFromHand(card);
                        }
                        // System.out.println();
                        winningCards.add(0, "Congratulation Player, You have won!");
                        updateChatBoxSystem(winningCards);
                    }
                    displayPlayersNewCards();
                    displayMainNDroppedPile();
                    updateCheckboxes();
                    turn = false;
                    opponentTurn();
                }else {
                    updateChatBoxSystem(new ArrayList<String>(){{ add("Please choose an appropriate card!");}});
                    //updateChatBoxSystem("Please choose an appropriate card!");
                }

            }
        });

        deckButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                deckButton.setEnabled(false);
                droppedButton.setEnabled(false);
                dropButton.setEnabled(true);
                Table.addCardToHand(MainPile.Draw());
                if(MainPile.getPile().isEmpty()){
                    DroppedCards.moveToMainPile();
                }
            }
        });

        droppedButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                if(!DroppedCards.getDroppedCards().isEmpty()){
                    deckButton.setEnabled(false);
                    droppedButton.setEnabled(false);
                    dropButton.setEnabled(true);
                    Table.addCardToHand(DroppedCards.drawFromDroppedCards());
                }
            }
        });

        helpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){

            }
        });

        mainManuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){

            }
        });

        Random random = new Random();
        turn = random.nextBoolean();
            
        frame.add(theScreen);

        if(!turn){
            opponentTurn();
        }else {
            playerTurn();
        }
        
        // frame.setSize(1600,900);
        // frame.setMinimumSize(new Dimension(1550, 666));
        // frame.setResizable(false);
        frame.pack();
        frame.setMinimumSize(new Dimension(frame.getWidth()+30, frame.getHeight()+30));
        frame.setVisible(true);
        
    }

    public static void updateChatBoxSystem(ArrayList<String> messages){
        playerMessageText.add(new JLabel("~~~~~~~~~~~~~~~~~"));
        for(String message: messages){
            playerMessageText.add(new JLabel(message));
            playerMessageText.get(playerMessageText.size()-1).setFont(new Font(Font.SERIF, Font.CENTER_BASELINE, 14));
            playerMessageText.get(playerMessageText.size()-1).setForeground(Color.YELLOW);
        }

        // playerMessageText.get(playerMessageText.size()-1).setPreferredSize(new Dimension(280, 100));
        // playerMessageText.get(playerMessageText.size()-1).setLineWrap(true);
        for(JLabel label: playerMessageText){
            chatBoxPanel.add(label);
        }

        chatBoxPanel.revalidate();
        chatBoxPanel.repaint();

        chatBoxContainer.revalidate();
        chatBoxContainer.repaint();
    }

    private static void opponentTurn() {
        updateChatBoxSystem(new ArrayList<String>(){{ add("Computers Turn: ");}});
        dropButton.setEnabled(false);
        deckButton.setEnabled(false);
        droppedButton.setEnabled(false);
        Table.makeComputerMove();
        displayOpponentCards();
        displayMainNDroppedPile();
        turn = true;
        deckButton.setEnabled(true);
        droppedButton.setEnabled(true);
    }

    private static void playerTurn(){
        updateChatBoxSystem(new ArrayList<String>(){{add("Players Turn: ");}});
        dropButton.setEnabled(false);
    }

    private static void updateCheckboxes(){
        Component[] oldCheckboxes = checkboxPanel.getComponents();
        for(Component checkbox: oldCheckboxes){
            checkboxPanel.remove(checkbox);
        }

        handOptions = new JCheckBox[Table.getPlayersHand().size()];
        for(int i = 0; i < Table.getPlayersHand().size(); i++){
            handOptions[i] = new JCheckBox(Table.getPlayersHand().get(i).description());
            checkboxPanel.add(handOptions[i]);
        }
        pickLabel.setForeground(Color.WHITE);
        checkboxPanel.add(dropButton);
        checkboxPanel.add(pickLabel);
        checkboxPanel.add(deckButton);
        checkboxPanel.add(droppedButton);
        checkboxPanel.add(helpButton);
        checkboxPanel.add(mainManuButton);

        checkboxPanel.revalidate();
        checkboxPanel.repaint();

        functPanel.revalidate();
        functPanel.repaint();
    }

    private static void displayOpponentCards() {
        Component[] initialHand = opponentContainer.getComponents();
        for(Component card: initialHand){
            opponentContainer.remove(card);
        }

        JPanel handPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        handPanel.setBackground(new Color(31, 37, 54));
        for(int i = 0; i < Table.getCompHand().size(); i++) {
            JPanel cardPanel = new JPanel();
            cardPanel.setBackground(new Color(31, 37, 54));
            cardPanel.setBorder(new LineBorder(Color.WHITE, 2));
            cardPanel.setPreferredSize(new Dimension(100, 150));
            handPanel.add(cardPanel);
        }
        opponentContainer.add(handPanel);

        opponentContainer.revalidate();
        opponentContainer.repaint();

        tablePanel.revalidate();
        tablePanel.repaint();

        theScreen.revalidate();
        theScreen.repaint();
    }

    private static void displayMainNDroppedPile() {
        Component[] initialPile = pilePanel.getComponents();
        for(Component card : initialPile){
            pilePanel.remove(card);
        }
        JPanel piles = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JPanel droppedPanel;
        JPanel deckPanel;
        String emptySymbol = "-";
        String nonEmptySymbol = "?";
        if(!DroppedCards.getDroppedCards().isEmpty()){
            String imagePath = "src/main/java/cosc220/minigame/" + DroppedCards.showTopDoppedCard().getSuit().getImage();
            System.out.println(imagePath);
            droppedPanel = createUnflippedCard(DroppedCards.showTopDoppedCard().getNumber().getRealValue(), imagePath);
            piles.add(droppedPanel);
        }else if(DroppedCards.getDroppedCards().isEmpty()){
            droppedPanel = createFlippedCard(emptySymbol);
            piles.add(droppedPanel);
        }
        if(!Table.deckIsEmpty()) {
            deckPanel = createFlippedCard(nonEmptySymbol);
            piles.add(deckPanel);
        }else if(Table.deckIsEmpty()){
            deckPanel = createFlippedCard(emptySymbol);
            piles.add(deckPanel);
        }
        pilePanel.add(piles);

        pilePanel.revalidate();
        pilePanel.repaint();

        tablePanel.revalidate();
        tablePanel.repaint();
        
        theScreen.revalidate();
        theScreen.repaint();
    }

    private static void displayPlayersNewCards() {
        Component[] initialHand = playersContainer.getComponents();
        for(Component card: initialHand){
            playersContainer.remove(card);
        }

        JPanel handPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        handPanel.setBackground(new Color(31, 37, 54));
        for(Card card : Table.getPlayersHand()){
            String imagePath = "src/main/java/cosc220/minigame/" + card.getSuit().getImage();
            JPanel cardPanel = createUnflippedCard(card.getNumber().getRealValue(), imagePath);
            handPanel.add(cardPanel);
        }

        playersContainer.add(handPanel);

        playersContainer.revalidate();
        playersContainer.repaint();

        tablePanel.revalidate();
        tablePanel.repaint();
        
        theScreen.revalidate();
        theScreen.repaint();
    }

    private static JPanel createUnflippedCard(String num, String kind){
        JPanel cardPanel = new JPanel();
        JPanel numberPanel = new JPanel();  // to keep the text in the center

        cardPanel.setBackground(new Color(31, 37, 54));
        numberPanel.setBackground(new Color(31, 37, 54));

        cardPanel.setBorder(new LineBorder(Color.WHITE, 1));
        cardPanel.setLayout(new GridLayout(0,1));

        numberPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        JLabel number = new JLabel(num);
        number.setFont(new Font(Font.SERIF, Font.BOLD, 42));
        number.setForeground(Color.WHITE);
        numberPanel.add(number);

        JLabel suit;
        try{
            Image image = new ImageIcon(kind).getImage();
            Image resized = image.getScaledInstance(50, 70, Image.SCALE_SMOOTH);
            suit = new JLabel(new ImageIcon(resized));
            cardPanel.add(numberPanel);
            cardPanel.add(suit);
        }catch(Exception e){
            System.out.println("Error drawing an Image");
        }
        cardPanel.setPreferredSize(new Dimension(100, 150));
        return cardPanel;
    }

    private static JPanel createFlippedCard(String letter) {
        JPanel pilePanel = new JPanel();
        JLabel lettlerLabel = new JLabel(letter);

        pilePanel.setBackground(new Color(31, 37, 54));

        pilePanel.setBorder(new LineBorder(Color.WHITE, 1));


        lettlerLabel.setHorizontalAlignment(SwingConstants.CENTER);

        lettlerLabel.setFont(new Font(Font.SERIF, Font.BOLD, 42));

        lettlerLabel.setForeground(Color.WHITE);

        lettlerLabel.setPreferredSize(new Dimension(100, 150));
        pilePanel.add(lettlerLabel);
        return pilePanel;
    }
    
    // public static ArrayList<Card> getTableComputerHand(){
    //     return computerPlayer.showPlayerHand();
    // }

    // public static ArrayList<Card> getTablePLayerHand(){
    //     return player.showPlayerHand();
    // }

    // public static void makeComputerMove(){
    //     computerPlayer.computerMoves();
    // }

    // public static boolean tableDeckIsEmpty() {
    //     return deck.isEmpty();
    // }
}


