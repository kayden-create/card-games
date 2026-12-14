import javax.swing.ImageIcon;
import java.awt.Image;
import javax.swing.JLabel;

public class Seven implements Cards {
    Image image;
    ImageIcon icon;
    JLabel label;
    CardSuit Suit;

    public Seven(CardSuit Suit) {
        icon = new ImageIcon();
        if(Suit == CardSuit.Heart){
            if(Util.osIsWindows()) {
                icon = new ImageIcon("card-games\\img\\Seven_Hearts.png");
            } else {
                icon = new ImageIcon("card-games/img/Seven_Hearts.png");
            }
        } else if(Suit == CardSuit.Diamond){
            if(Util.osIsWindows()) {
                icon = new ImageIcon("card-games\\img\\Seven_Diamonds.png");
            } else {
                icon = new ImageIcon("card-games/img/Seven_Diamonds.png");
            }
        }else if(Suit == CardSuit.Spade){
            if(Util.osIsWindows()) {
                icon = new ImageIcon("card-games\\img\\Seven_Spades.png");
            } else {
                icon = new ImageIcon("card-games/img/Seven_Spades.png");
            }
        }else if(Suit == CardSuit.Club){
            if(Util.osIsWindows()) {
                icon = new ImageIcon("card-games\\img\\Seven_Clubs.png");
            } else {
                icon = new ImageIcon("card-games/img/Seven_Clubs.png");
            }
        }
        if(icon.getImage() != null && icon.getImage().getWidth(null) > 0) {
            image = icon.getImage();
            icon = new ImageIcon(image.getScaledInstance(75, 100, java.awt.Image.SCALE_SMOOTH));
        }
        label = new JLabel(icon);
        this.Suit = Suit;
    }

    @Override public JLabel drawCard() { return label; }
    @Override public void setBounds(int x, int y, int width, int height) { label.setBounds(x, y, width, height); }
    @Override public void canPlay() {}
    @Override public CardNumber getNumber(){ return CardNumber.Seven; }
    @Override public CardSuit getSuit(){ return Suit; }
    public CardValue getValue(){ return CardValue.Undefined; }
}
