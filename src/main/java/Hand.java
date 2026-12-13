import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Hand {
    private final List<Cards> cards = new ArrayList<>();

    public void addCard(Cards card) {
        if (card != null) {
            cards.add(card);
        }
    }

    public void removeCard(Cards card) {
        cards.remove(card);
    }

    public void clear() {
        cards.clear();
    }

    public int size() {
        return cards.size();
    }

    public Cards getCard(int index) {
        return cards.get(index);
    }

    public List<Cards> getCards() {
        return Collections.unmodifiableList(cards);
    }
}
