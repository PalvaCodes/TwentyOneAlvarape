package ca.sheridancollege.alvarape.twentyone;

import java.util.ArrayList;

public class CardHand {

    private ArrayList<FaceCard> handCards;

    public CardHand() {
        handCards = new ArrayList<>();
    }

    public void addCard(FaceCard card) {
        handCards.add(card);
    }

    public int getValue() {
        int total = 0;
        int aces = 0;
        for (FaceCard card : handCards) {
            total += card.getValue();
            if (card.getRank().equals("Ace")) {
                aces++;
            }
        }
        while (total > 21 && aces > 0) {
            total -= 10;
            aces--;
        }
        return total;
    }

    public void clear() {
        handCards.clear();
    }

    public FaceCard getFirstCard() {
        return handCards.get(0);
    }

    @Override
    public String toString() {
        return handCards.toString();
    }
}
