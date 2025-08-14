package ca.sheridancollege.alvarape.twentyone;

public class Contestant extends Player {

    private CardHand myHand;
    private CardShoe shoe;

    public Contestant(String name) {
        super(name);
        myHand = new CardHand();
        shoe = new CardShoe();
    }

    public void drawCard() {
        myHand.addCard(shoe.dealOne());
    }

    public void showHand() {
        System.out.println(getName() + "'s cards: " + myHand);
        System.out.println("Total value: " + myHand.getValue());
    }

    public int getHandValue() {
        return myHand.getValue();
    }

    public void resetHand() {
        myHand.clear();
    }

    @Override
    public void play() {
    }
}
