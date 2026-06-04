import java.awt.*;
import javax.swing.*;

public class NewspaperTemplate extends JFrame {

    public NewspaperTemplate() {
        setTitle("Newspaper Template");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Newspaper Title
        JLabel newspaperTitle = new JLabel("THE DAILY NEWS", SwingConstants.CENTER);
        newspaperTitle.setFont(new Font("Serif", Font.BOLD, 30));
        add(newspaperTitle, BorderLayout.NORTH);

        // Main Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new GridLayout(1, 2, 10, 10));

        // Left Article
        JTextArea article1 = new JTextArea();
        article1.setText(
                "HEADLINE 1\n\n" +
                "Write your first news article here.\n\n" +
                "Is balen shah's outfit hard."
        );
        article1.setLineWrap(true);
        article1.setWrapStyleWord(true);

        // Right Article
        JTextArea article2 = new JTextArea();
        article2.setText(
                "HEADLINE 2\n\n" +
                "Write your second news article here.\n\n" +
                "Is harka sampang secretly in love with balen."
        );
        article2.setLineWrap(true);
        article2.setWrapStyleWord(true);

        contentPanel.add(new JScrollPane(article1));
        contentPanel.add(new JScrollPane(article2));

        add(contentPanel, BorderLayout.CENTER);

        // Footer
        JLabel footer = new JLabel("Date: __________", SwingConstants.CENTER);
        add(footer, BorderLayout.SOUTH);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new NewspaperTemplate());
    }
}