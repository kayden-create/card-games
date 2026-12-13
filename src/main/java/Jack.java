import javax.swing.ImageIcon;
import java.awt.Image;
import javax.swing.JLabel;

public class Jack implements Cards {
    Image image;
    ImageIcon icon;
    JLabel label;
    CardSuit Suit;

    public Jack(CardSuit Suit) {
        icon = new ImageIcon();
        label = new JLabel(icon);
        this.Suit = Suit;
    }

    @Override public JLabel drawCard() { return label; }
    @Override public void setBounds(int x, int y, int width, int height) { label.setBounds(x, y, width, height); }
    @Override public void canPlay() {}
    @Override public CardNumber getNumber(){ return CardNumber.Jack; }
    @Override public CardSuit getSuit(){ return Suit; }
    public CardValue getValue(){ return CardValue.Undefined; }
}
