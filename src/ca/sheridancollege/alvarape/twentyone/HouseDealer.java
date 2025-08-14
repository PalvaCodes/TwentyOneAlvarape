package ca.sheridancollege.alvarape.twentyone;

public class HouseDealer {

    private CardHand dealerHand;
    private CardShoe shoe;

    public HouseDealer() {
        dealerHand = new CardHand();
        shoe = new CardShoe();
    }

    public void drawCard() {
        dealerHand.addCard(shoe.dealOne());
    }

    public void showFirstCard() {
        System.out.println("Dealer shows: " + dealerHand.getFirstCard());
    }

    public void revealHand() {
        System.out.println("Dealer's hand: " + dealerHand);
        System.out.println("Dealer total: " + dealerHand.getValue());
    }

    public int getHandValue() {
        return dealerHand.getValue();
    }

    public void resetHand() {
        dealerHand.clear();
    }
}
