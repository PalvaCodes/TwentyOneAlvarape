package ca.sheridancollege.alvarape.twentyone;

import java.util.ArrayList;

public class CardBundle<T> {

    protected ArrayList<T> collection;

    public CardBundle() {
        collection = new ArrayList<>();
    }

    public void add(T card) {
        collection.add(card);
    }

    public ArrayList<T> getCards() {
        return collection;
    }

    public void clear() {
        collection.clear();
    }
}
