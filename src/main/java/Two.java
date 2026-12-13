import javax.swing.ImageIcon;
import java.awt.Image;
import javax.swing.JLabel;
//import javax.swing.JFrame;

public class Two implements Cards {
    Image image;
    ImageIcon icon;
    JLabel label;
    CardSuit Suit;

    public Two(CardSuit Suit) {
        icon = new ImageIcon();
        if(Suit == CardSuit.Heart){
            if(Util.osIsWindows()) {
                icon = new ImageIcon("card-games\\img\\Two_Hearts.png");
            } else {
                icon = new ImageIcon("card-games/img/Two_Hearts.png");
            }
        }
        if(icon.getImage() != null && icon.getImage().getWidth(null) > 0) {
            image = icon.getImage();
            icon = new ImageIcon(image.getScaledInstance(75, 100, java.awt.Image.SCALE_SMOOTH));
        }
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
        return CardNumber.Two;
    }

    @Override
    public CardSuit getSuit(){
        return Suit;
    }
    public CardValue getValue(){
        return CardValue.Undefined;
    }
}
