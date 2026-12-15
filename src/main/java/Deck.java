import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Deck {
    private static final int MAX_CARDS = 104;
    private static final int DEFAULT_HAND_SIZE = 5;
    private String gameName;
    private final List<Cards> remainingCards = new ArrayList<>();

    public void setGameName(String gameName) {
        this.gameName = gameName;
    }

    public String getGameName() {
        return gameName;
    }
    public void setCards(String gameName, Cards[] cards) {
        java.util.Arrays.fill(cards, null);
        if (cards.length > MAX_CARDS)
            throw new IllegalArgumentException("Deck cannot exceed 104 cards");
        this.gameName = gameName;
        remainingCards.clear();
        
        CardSuit[] suits = CardSuit.values();
        if (cards.length < 2 * suits.length * 10)
            throw new IllegalArgumentException("cards must hold at least 80 cards");

        int i = 0;
        if(gameName.equals("Poker")|| gameName.equals("Blackjack")){
        for (int deck = 0; deck < 2; deck++)
            for (int suit = 0; suit < suits.length; suit++) {
                CardSuit cardSuit = suits[suit];
                cards[i++] = new Ace(cardSuit);
                cards[i++] = new Two(cardSuit);
                cards[i++] = new Three(cardSuit);
                cards[i++] = new Four(cardSuit);
                cards[i++] = new Five(cardSuit);
                cards[i++] = new Six(cardSuit);
                cards[i++] = new Seven(cardSuit);
                cards[i++] = new Eight(cardSuit);
                cards[i++] = new Nine(cardSuit);
                cards[i++] = new Ten(cardSuit);
                // cards[i++] = new Jack(cardSuit);
                // cards[i++] = new Queen(cardSuit);
                // cards[i++] = new King(cardSuit);
            
            }
        }
        else if(gameName.equals("Pepper")){
             for (int suit = 0; suit < suits.length; suit++) {
                CardSuit cardSuit = suits[suit];
                cards[i++] = new Nine(cardSuit);
                cards[i++] = new Ten(cardSuit);
                // cards[i++] = new Jack(cardSuit);
                // cards[i++] = new Queen(cardSuit);
                // cards[i++] = new King(cardSuit);    
            }
        }
        else if(gameName.equals("Sevens")){
            for (int suit = 0; suit < suits.length; suit++) {
                CardSuit cardSuit = suits[suit];
                cards[i++] = new Ace(cardSuit);
                cards[i++] = new Two(cardSuit);
                cards[i++] = new Three(cardSuit);
                cards[i++] = new Four(cardSuit);
                cards[i++] = new Five(cardSuit);
                cards[i++] = new Six(cardSuit);
                cards[i++] = new Seven(cardSuit);
                cards[i++] = new Eight(cardSuit);
                cards[i++] = new Nine(cardSuit);
                cards[i++] = new Ten(cardSuit);
                // cards[i++] = new Jack(cardSuit);
                // cards[i++] = new Queen(cardSuit);
                // cards[i++] = new King(cardSuit);
    
        }
                 // cards[i++] = new joker
    }           
    
        else{
            for (int suit = 0; suit < suits.length; suit++) {
                CardSuit cardSuit = suits[suit];
                cards[i++] = new Ace(cardSuit);
                cards[i++] = new Two(cardSuit);
                cards[i++] = new Three(cardSuit);
                cards[i++] = new Four(cardSuit);
                cards[i++] = new Five(cardSuit);
                cards[i++] = new Six(cardSuit);
                cards[i++] = new Seven(cardSuit);
                cards[i++] = new Eight(cardSuit);
                cards[i++] = new Nine(cardSuit);
                cards[i++] = new Ten(cardSuit);
                // cards[i++] = new Jack(cardSuit);
                // cards[i++] = new Queen(cardSuit);
                // cards[i++] = new King(cardSuit);
        }
    }
        for (Cards card : cards) {
            if (card != null) {
                remainingCards.add(card);
            }
        }
    }

    public void dealCards(Cards[] cards, Hand hand){
        dealCards(cards, hand, DEFAULT_HAND_SIZE);
    }

    public void dealCards(Cards[] cards, Hand hand, int handSize){
        if (cards == null) {
            throw new IllegalArgumentException("cards cannot be null");
        }
        if (hand == null) {
            throw new IllegalArgumentException("hand cannot be null");
        }
        if (handSize < 0) {
            throw new IllegalArgumentException("handSize cannot be negative");
        }

        List<Cards> availableCards = new ArrayList<>(remainingCards);
        if (availableCards.size() < handSize) {
            throw new IllegalStateException("Not enough cards to deal a hand of " + handSize);
        }
        Collections.shuffle(availableCards);
        for (int i = 0; i < handSize; i++) {
            Cards card = availableCards.remove(0);
            hand.addCard(card);
            remainingCards.remove(card);
        }
    }

    /**
     * Draws a card without automatically placing it in a hand.
     */
    public Cards drawCard(Cards[] cards) {
        return drawCard(cards, null, false);
    }

    /**
     * Draws a card and adds it to the supplied hand.
     */
    public Cards drawCard(Cards[] cards, Hand hand) {
        return drawCard(cards, hand, true);
    }

    /**
     * Draws a card and optionally adds it to a hand.
     * set addToHand to false for callers that want to retain or display the
     * card outside of the player's hand.
     */
    public Cards drawCard(Cards[] cards, Hand hand, boolean addToHand) {
        if (cards == null) {
            throw new IllegalArgumentException("cards cannot be null");
        }
        List<Cards> availableCards = new ArrayList<>(remainingCards);
        if (availableCards.isEmpty()) {
            throw new IllegalStateException("There are no cards left to draw");
        }

        Collections.shuffle(availableCards);
        Cards drawnCard = availableCards.get(0);
        remainingCards.remove(drawnCard);
        if (addToHand && hand != null) {
            hand.addCard(drawnCard);
        }
        return drawnCard;
    }

    public void DrawCards(Cards[] cards, Hand hand) {
        drawCard(cards, hand, true);
    }

}
