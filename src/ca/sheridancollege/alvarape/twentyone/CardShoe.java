package ca.sheridancollege.alvarape.twentyone;

import java.util.ArrayList;
import java.util.Collections;

public class CardShoe {

    private ArrayList<FaceCard> cards;

    public CardShoe() {
        cards = new ArrayList<>();
        for (String suit : FaceCard.SUITS) {
            for (String rank : FaceCard.RANKS) {
                cards.add(new FaceCard(rank, suit));
            }
        }
        shuffle();
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public FaceCard dealOne() {
        if (cards.isEmpty()) {
            shuffle();
        }
        return cards.remove(0);
    }
}
