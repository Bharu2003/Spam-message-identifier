package spamfilter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class SpamClassifier extends JFrame implements ActionListener {
    private JTextArea inputArea;
    private JButton checkButton;
    private JLabel resultLabel;

    private final Set<String> spamKeywords = new HashSet<>(Arrays.asList(
        "win", "free", "offer", "buy now", "click here", "lottery", "money", "urgent", "gift", "prize", "limited", "deal"
    ));

    public SpamClassifier() {
        setTitle("Spam Message Classifier");
        setSize(500, 400);
        setLayout(new BorderLayout());

        inputArea = new JTextArea("Enter message here...");
        inputArea.setLineWrap(true);
        inputArea.setFont(new Font("Arial", Font.PLAIN, 16));

        checkButton = new JButton("Check for Spam");
        checkButton.addActionListener(this);

        resultLabel = new JLabel("Result: ", JLabel.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 18));

        add(new JScrollPane(inputArea), BorderLayout.CENTER);
        add(checkButton, BorderLayout.SOUTH);
        add(resultLabel, BorderLayout.NORTH);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String message = inputArea.getText().toLowerCase();
        boolean isSpam = spamKeywords.stream().anyMatch(message::contains);

        if (isSpam) {
            resultLabel.setText("Result: 🚫 This is a SPAM message!");
            resultLabel.setForeground(Color.RED);
        } else {
            resultLabel.setText("Result: ✅ This is NOT a spam message.");
            resultLabel.setForeground(new Color(0, 128, 0)); 
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SpamClassifier());
    }
}

