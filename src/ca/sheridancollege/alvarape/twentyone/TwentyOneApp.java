package ca.sheridancollege.alvarape.twentyone;

public class TwentyOneApp {

    public static void main(String[] args) {
        System.out.println("=== Welcome to 21! ===");
        System.out.println("Try and beat the dealer...");

        TwentyOneTable gameTable = new TwentyOneTable("Friendly Match");
        gameTable.play();
    }
}
