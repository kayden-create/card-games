import javax.swing.ImageIcon;
import java.awt.Image;
import javax.swing.JLabel;
//import javax.swing.JFrame;

public class Ace implements Cards {
    Image image;
    ImageIcon icon;
    JLabel label;
    CardSuit Suit;

    public Ace(CardSuit Suit) {
        // Initialize the pawn image
        if(Suit == CardSuit.Heart){
            if(Util.osIsWindows()) {
                icon = new ImageIcon("card-games\\img\\Ace_Hearts.png");
            } else {
                icon = new ImageIcon("card-games/img/Ace_Hearts.png");
            }
        } else if(Suit == CardSuit.Diamond){
            if(Util.osIsWindows()) {
                icon = new ImageIcon("card-games\\img\\Ace_Diamonds.png");
            } else {
                icon = new ImageIcon("card-games/img/Ace_Diamonds.png");
            }
        }else if(Suit == CardSuit.Spade){
            if(Util.osIsWindows()) {
                icon = new ImageIcon("card-games\\img\\Ace_Spades.png");
            } else {
                icon = new ImageIcon("card-games/img/Ace_Spades.png");
            }
        }else if(Suit == CardSuit.Club){
            if(Util.osIsWindows()) {
                icon = new ImageIcon("card-games\\img\\Ace_Clubs.png");
            } else {
                icon = new ImageIcon("card-games/img/Ace_Clubs.png");
            }
        }

        image = icon.getImage();
        icon = new ImageIcon(image.getScaledInstance(75, 100, java.awt.Image.SCALE_SMOOTH));
        label = new JLabel(icon);
        this.Suit = Suit;
    }

    @Override
    public JLabel drawCard() {
        return label;
    }

    @Override
    public void setBounds(int x, int y, int width, int height) {
        label.setBounds(x, y, width, height);
    }

    @Override
    public void canPlay() {
    }

    @Override
    public CardNumber getNumber(){
        return CardNumber.Ace;
    }

    @Override
    public CardSuit getSuit(){
        return Suit;
    }
    public CardValue getValue(){
        return CardValue.Undefined;
    }
}
