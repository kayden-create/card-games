import javax.swing.JLabel;
enum CardNumber {
    Ace, Two, Three, Four, Five, Six, Seven, Eight, Nine, Ten, Jack, Queen, King
}

enum CardSuit {
    Heart, Diamond, Spade, Club
}
enum CardValue{
    Trump, NonTrump, Undefined
}

public interface Cards {
    JLabel drawCard();
    void canPlay();
    void setBounds(int x, int y, int width, int height);
    CardNumber getNumber();
    CardSuit getSuit();
    CardValue getValue();
}

