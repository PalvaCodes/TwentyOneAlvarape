package ca.sheridancollege.alvarape.twentyone;

import java.util.Scanner;

public class TwentyOneTable extends Game {

    private Contestant player;
    private HouseDealer dealer;

    public TwentyOneTable(String gameName) {
        super(gameName);
        this.player = new Contestant("Player");
        this.dealer = new HouseDealer();
    }

    @Override
    public void play() {
        Scanner input = new Scanner(System.in);
        boolean keepPlaying = true;

        while (keepPlaying) {
            player.resetHand();
            dealer.resetHand();

            player.drawCard();
            dealer.drawCard();
            player.drawCard();
            dealer.drawCard();

            player.showHand();
            dealer.showFirstCard();


            while (player.getHandValue() < 21) {
                System.out.print("Hit (H) or Stand (S)? ");
                String choice = input.nextLine().trim().toUpperCase();
                if (choice.equals("H")) {
                    player.drawCard();
                    player.showHand();
                } else {
                    break;
                }
            }

            dealer.revealHand();
            while (dealer.getHandValue() < 17) {
                dealer.drawCard();
                dealer.revealHand();
            }

            if (player.getHandValue() > 21) {
                System.out.println("You bust! Dealer wins.");
            } else if (dealer.getHandValue() > 21 || player.getHandValue() > dealer.getHandValue()) {
                System.out.println("You win!");
            } else if (player.getHandValue() < dealer.getHandValue()) {
                System.out.println("Dealer wins!");
            } else {
                System.out.println("It's a tie!");
            }

            System.out.print("Play another round? (Y/N) ");
            String again = input.nextLine().trim().toUpperCase();
            if (!again.equals("Y")) {
                keepPlaying = false;
            }
        }
    }

    @Override
    public void declareWinner() {
    }
}
