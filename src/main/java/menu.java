import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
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

public class menu extends JFrame {
    private static final Color COLOR = new Color(31, 69, 65);
    private static final Color HOVER_COLOR = new Color(47, 101, 91);
    private static final Color TEXT_COLOR = new Color(245, 239, 220);

    private final JLabel selectionLabel = new JLabel("CHOOSE A GAME TO GET STARTED", SwingConstants.CENTER);
    private ActionListener gameSelectionListener;
    private String selectedGame;

    public menu() {
        //sets up and lightly designs tha background
        super("The Card Club");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(760, 540));
        setSize(900, 620);
        setLocationRelativeTo(null);

        JPanel content = new BackgroundPanel();
        content.setBorder(new EmptyBorder(42, 64, 34, 64));
        content.setLayout(new BorderLayout(0, 28));
        setContentPane(content);

        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 8));
        heading.setOpaque(false);

        JLabel title = new JLabel("THE CARD CLUB", SwingConstants.CENTER);
        title.setForeground(TEXT_COLOR);
        title.setFont(new Font("Serif", Font.BOLD, 38));

        JLabel subtitle = new JLabel("PICK YOUR NEXT TABLE", SwingConstants.CENTER);
        subtitle.setForeground(new Color(192, 202, 177));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));

        heading.add(title);
        heading.add(subtitle);
        content.add(heading, BorderLayout.NORTH);
        //makes and adds the buttons
        JPanel games = new JPanel(new GridLayout(2, 5, 14, 14));
        games.setOpaque(false);
        String[] gameNames = {
            "Poker", "Blackjack", "Pepper", "Sevens", "Golf",
            "Hearts", "BS", "Garbage", "Solitaire", "Peanuts"
        };
        for (String gameName : gameNames) {
            games.add(createGameButton(gameName));
        }
        content.add(games, BorderLayout.CENTER);
        //makes it even cooller
        JPanel footer = new JPanel(new GridLayout(2, 1, 0, 8));
        footer.setOpaque(false);
        selectionLabel.setForeground(TEXT_COLOR);
        selectionLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        JLabel Motto = new JLabel("GOOD CARDS. GOOD COMPANY.", SwingConstants.CENTER);
        Motto.setForeground(new Color(149, 169, 148));
        Motto.setFont(new Font("SansSerif", Font.PLAIN, 11));
        footer.add(selectionLabel);
        footer.add(Motto);
        content.add(footer, BorderLayout.SOUTH);
    }
    //so i dont have this written a thousand times, i made it so buttons can be made using this funciton
    private JButton createGameButton(final String gameName) {
        final JButton button = new JButton(gameName);
        button.setForeground(TEXT_COLOR);
        button.setBackground(COLOR);
        button.setFont(new Font("SansSerif", Font.BOLD, 16));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(112, 145, 118), 1),
                new EmptyBorder(12, 8, 12, 8)));
        button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        button.setOpaque(true);
        button.addActionListener(event -> {
            selectedGame = gameName;
            selectionLabel.setText("READY TO PLAY: " + gameName.toUpperCase());
            if (gameSelectionListener != null) {
                gameSelectionListener.actionPerformed(new ActionEvent(
                        button, ActionEvent.ACTION_PERFORMED, gameName));
            }
        });
        //makes the buttons pop when covered
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent event) {
                button.setBackground(HOVER_COLOR);
            }

            @Override
            public void mouseExited(MouseEvent event) {
                button.setBackground(COLOR);
            }
        });
        return button;
    }

    public void setGameSelectionListener(ActionListener listener) {
        gameSelectionListener = listener;
    }

    public String getSelectedGame() {
        return selectedGame;
    }

    public void display() {
        setVisible(true);
        toFront();
    }

    public void undisplay() {
        setVisible(false);
    }

    public void copyWindowState(JFrame previousWindow) {
        setBounds(previousWindow.getBounds());
        setExtendedState(previousWindow.getExtendedState());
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
