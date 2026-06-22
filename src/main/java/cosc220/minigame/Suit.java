package main.java.cosc220.minigame;


public enum Suit {
    spades("img/spades.png"),
    club("img/club.png"),
    diamond("img/diamond.png"),
    heart("img/heart.png");

    private String image;

    private Suit(String image) {
        this.image = image;
    }

    public String getImage() {
        return this.image;
    }

}

