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
