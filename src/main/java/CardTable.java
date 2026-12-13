import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
public class CardTable extends JFrame {
    private static final Color Felt = new Color(26, 94, 48);
    private static final Color Rim = new Color(92, 56, 36);
    private static final Color COLOR = new Color(31, 69, 65);
    private static final Color TEXT_COLOR = new Color(245, 239, 220);
    private ActionListener backListener;
    private final JPanel feltTable;
    private final JPanel handPanel;
    private Hand hand;
    
    public CardTable(){
        super("The Card Club");
        JPanel Table = new BackgroundPanel();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(760, 540));
        setSize(900, 620);
        setLocationRelativeTo(null);

        Table.setBorder(new EmptyBorder(42, 64, 34, 64));
        Table.setLayout(new BorderLayout(0, 28));
        setContentPane(Table);

        JButton backButton = new JButton("Back");
        backButton.setForeground(TEXT_COLOR);
        backButton.setBackground(COLOR);
        backButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        backButton.setFocusPainted(false);
        backButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(112, 145, 118), 1),
                new EmptyBorder(8, 14, 8, 14)));
        backButton.addActionListener(event -> {
            if (backListener != null) {
                backListener.actionPerformed(new ActionEvent(
                        backButton, ActionEvent.ACTION_PERFORMED, "Back"));
            }
        });

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.add(backButton, BorderLayout.WEST);
        Table.add(topBar, BorderLayout.NORTH);

        feltTable = new JPanel(new BorderLayout());
        feltTable.setBackground(Felt);
        Table.add(feltTable, BorderLayout.CENTER);
        feltTable.setBorder(BorderFactory.createLineBorder(Rim, 15));

        handPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        handPanel.setOpaque(false);
        feltTable.add(handPanel, BorderLayout.SOUTH);
        hand = new Hand();
    }

    public void setGame(String gameName) {
        setTitle(gameName + " - The Card Club");
    }

    public void setHand(Hand hand) {
        this.hand = hand != null ? hand : new Hand();
        displayHand();
    }

    public void addCardToHand(Cards card) {
        if (card != null) {
            hand.addCard(card);
            displayHand();
        }
    }

    public Hand getHand() {
        return hand;
    }

    public void displayHand() {
        handPanel.removeAll();
        for (Cards card : hand.getCards()) {
            handPanel.add(card.drawCard());
        }
        handPanel.revalidate();
        handPanel.repaint();
    }

    public void copyWindowState(JFrame previousWindow) {
        setBounds(previousWindow.getBounds());
        setExtendedState(previousWindow.getExtendedState());
    }

    public void setBackListener(ActionListener listener) {
        backListener = listener;
    }



//show and hide
    public void display() {
        setVisible(true);
        toFront();
    }

    public void undisplay() {
        setVisible(false);
    }
   //makes it all the cooller
    private static class BackgroundPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g2 = (Graphics2D) graphics.create();
            g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g2.setPaint(new java.awt.GradientPaint(
                    0, 0, new Color(18, 49, 48),
                    getWidth(), getHeight(), new Color(24, 35, 38)));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
        }
    }

}

