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
            Deck deck = new Deck();
            Cards[] cards = new Cards[104];
            menu.setGameSelectionListener(event -> {
                deck.setGameName(event.getActionCommand());
                String selectedGame = deck.getGameName();
                try {
                    deck.setCards(selectedGame, cards);
                    Hand hand = new Hand();
                    deck.dealCards(cards, hand, getStartingHandSize(selectedGame));
                    Table.setHand(hand);
                } catch (RuntimeException exception) {
                    JOptionPane.showMessageDialog(
                            menu,
                            exception.getMessage(),
                            "Unable to deal cards",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Table.copyWindowState(menu);
                menu.undisplay();
                Table.setGame(selectedGame);
                Table.display();

            });
            Table.setDrawListener(event -> {
                try {
                    deck.drawCard(cards, Table.getHand(), true);
                    Table.displayHand();
                } catch (RuntimeException exception) {
                    JOptionPane.showMessageDialog(
                            Table,
                            exception.getMessage(),
                            "Unable to draw card",
                            JOptionPane.ERROR_MESSAGE);
                }
            });
            Table.setBackListener(event -> {
                menu.copyWindowState(Table);
                Table.undisplay();
                menu.display();
            });
            menu.display();
        });
    }

    private static int getStartingHandSize(String gameName) {
        if ("Blackjack".equals(gameName)) {
            return 2;
        }
        if ("Pepper".equals(gameName)) {
            return 6;
        }
        return 5;
    }

}
