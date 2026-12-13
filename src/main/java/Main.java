import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.ImageIcon;
import javax.swing.Icon;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import java.awt.GridLayout;
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            menu menu = new menu();
            CardTable Table = new CardTable();
            menu.setGameSelectionListener(event -> {
                String selectedGame = event.getActionCommand();
                Table.copyWindowState(menu);
                menu.undisplay();
                Table.setGame(selectedGame);
                Hand hand = new Hand();
               // hand.addCard(new Ace(CardSuit.Diamond));
                //hand.addCard(new Ace(CardSuit.Heart));
                //hand.addCard(new Ace(CardSuit.Spade));
                //hand.addCard(new Ace(CardSuit.Club));
                //hand.addCard(new Two(CardSuit.Heart));
                //hand.addCard(new Three(CardSuit.Heart));
                hand.addCard(new Four(CardSuit.Heart));
                hand.addCard(new Five(CardSuit.Heart));
                hand.addCard(new Six(CardSuit.Heart));
                hand.addCard(new Seven(CardSuit.Heart));
                hand.addCard(new Eight(CardSuit.Heart));
                hand.addCard(new Nine(CardSuit.Heart));
                hand.addCard(new Ten(CardSuit.Heart));
        

                Table.setHand(hand);
                Table.display();

            });
            Table.setBackListener(event -> {
                menu.copyWindowState(Table);
                Table.undisplay();
                menu.display();
            });
            menu.display();
        });
    }

}
