import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.FlowLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.ImageIcon;
import javax.swing.Icon;
import java.awt.Image;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.IdentityHashMap;
import java.util.Map;
import javax.swing.Timer;
public class CardTable extends JFrame {
    private static final Color Felt = new Color(26, 94, 48);
    private static final Color Rim = new Color(92, 56, 36);
    private static final Color Gold = new Color(212 ,175, 55);
    private static final Color COLOR = new Color(31, 69, 65);
    private static final Color TEXT_COLOR = new Color(245, 239, 220);
    private ActionListener backListener;
    private final JPanel feltTable;
    private final JPanel handPanel;
    private Hand hand;
    private final JButton drawButton;
    private ActionListener drawListener;
    private final Map<Cards, Image> originalCardImages = new IdentityHashMap<>();
    private final Map<Cards, ImageIcon> scaledCardIcons = new IdentityHashMap<>();
    private int scaledCardWidth;
    private int scaledCardHeight;
    private final Timer resizeTimer;
    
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
        drawButton = createDrawButton();
        topBar.add(drawButton, BorderLayout.EAST);
        Table.add(topBar, BorderLayout.NORTH);

        feltTable = new JPanel(new BorderLayout());
        feltTable.setBackground(Felt);
        Table.add(feltTable, BorderLayout.CENTER);
        feltTable.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Gold, 3),
                BorderFactory.createLineBorder(Rim, 15)));

        handPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        handPanel.setOpaque(false);
        feltTable.add(handPanel, BorderLayout.SOUTH);
        hand = new Hand();
        resizeTimer = new Timer(40, event -> scaleCardsToHand());
        resizeTimer.setRepeats(false);
        handPanel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent event) {
                scheduleCardScale();
            }
        });
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent event) {
                scheduleCardScale();
            }
        });
    }

    public void setGame(String gameName) {
        setTitle(gameName + " - The Card Club");
        setDrawEnabled(supportsDrawCard(gameName));
    }

    public void setDrawEnabled(boolean enabled) {
        drawButton.setVisible(enabled);
    }

    public void setDrawListener(ActionListener listener) {
        drawListener = listener;
    }

    public static boolean supportsDrawCard(String gameName) {
        return "Blackjack".equals(gameName)
                || "Garbage".equals(gameName)
                || "Golf".equals(gameName)
                || "Peanuts".equals(gameName)
                || "Solitare".equals(gameName)
                || "Solitaire".equals(gameName);
    }

    private JButton createDrawButton() {
        JButton button = new JButton("Draw Card");
        button.setForeground(TEXT_COLOR);
        button.setBackground(COLOR);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(112, 145, 118), 1),
                new EmptyBorder(8, 14, 8, 14)));
        button.addActionListener(event -> {
            if (drawListener != null) {
                drawListener.actionPerformed(new ActionEvent(
                        button, ActionEvent.ACTION_PERFORMED, "Draw Card"));
            }
        });
        return button;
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
            JLabel label = card.drawCard();
            Icon icon = label.getIcon();
            if (icon instanceof ImageIcon) {
                originalCardImages.putIfAbsent(card, ((ImageIcon) icon).getImage());
            }
            handPanel.add(label);
        }
        handPanel.revalidate();
        handPanel.repaint();
        scheduleCardScale();
    }

    private void scheduleCardScale() {
        resizeTimer.restart();
    }

    private void scaleCardsToHand() {
        java.util.List<Cards> cards = hand.getCards();
        if (cards.isEmpty()) {
            return;
        }

        double backdropScale = Math.min(
                getWidth() / 900.0,
                getHeight() / 620.0);
        backdropScale = Math.max(0.75, backdropScale);

        int cardWidth = (int) Math.round(75 * backdropScale);
        int cardHeight = (int) Math.round(cardWidth * 4.0 / 3.0);

        int availableWidth = handPanel.getWidth();
        if (availableWidth > 0) {
            int widthForCards = (availableWidth - 12 * (cards.size() + 1)) / cards.size();
            if (widthForCards > 0) {
                cardWidth = Math.min(cardWidth, widthForCards);
                cardHeight = (int) Math.round(cardWidth * 4.0 / 3.0);
            }
        }

        cardWidth = Math.max(36, cardWidth);
        cardHeight = (int) Math.round(cardWidth * 4.0 / 3.0);

        if (scaledCardWidth != cardWidth || scaledCardHeight != cardHeight) {
            scaledCardIcons.clear();
        }
        for (Cards card : cards) {
            JLabel label = card.drawCard();
            Image original = originalCardImages.get(card);
            if (original != null) {
                ImageIcon scaledIcon = scaledCardIcons.get(card);
                if (scaledIcon == null) {
                    scaledIcon = new ImageIcon(original.getScaledInstance(
                            cardWidth, cardHeight, Image.SCALE_SMOOTH));
                    scaledCardIcons.put(card, scaledIcon);
                }
                label.setIcon(scaledIcon);
            }
            label.setPreferredSize(new Dimension(cardWidth, cardHeight));
            label.setMinimumSize(new Dimension(cardWidth, cardHeight));
            label.setMaximumSize(new Dimension(cardWidth, cardHeight));
        }
        scaledCardWidth = cardWidth;
        scaledCardHeight = cardHeight;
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

