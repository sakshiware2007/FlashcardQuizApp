import javax.swing.*;
import java.awt.*;

public class FlashcardQuizApp extends JFrame {

    FlashcardManager manager = new FlashcardManager();

    JLabel questionLabel;
    JTextArea answerArea;

    JButton showButton;
    JButton nextButton;
    JButton previousButton;
    JButton addButton;
    JButton editButton;
    JButton deleteButton;

    int current = 0;

    public FlashcardQuizApp() {

        manager.addFlashcard(new Flashcard("What is Java?", "Java is an Object-Oriented Programming Language."));
        manager.addFlashcard(new Flashcard("What is JVM?", "Java Virtual Machine."));
        manager.addFlashcard(new Flashcard("What is OOP?", "Object-Oriented Programming."));

        setTitle("Flashcard Quiz App");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        questionLabel = new JLabel("", SwingConstants.CENTER);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 22));

        answerArea = new JTextArea();
        answerArea.setEditable(false);
        answerArea.setLineWrap(true);

        JPanel buttonPanel = new JPanel();

        previousButton = new JButton("Previous");
        showButton = new JButton("Show Answer");
        nextButton = new JButton("Next");
        addButton = new JButton("Add");
        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");

        buttonPanel.add(previousButton);
        buttonPanel.add(showButton);
        buttonPanel.add(nextButton);
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        add(questionLabel, BorderLayout.NORTH);
        add(new JScrollPane(answerArea), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        displayQuestion();

        showButton.addActionListener(e ->
                answerArea.setText(manager.getFlashcard(current).getAnswer()));

        nextButton.addActionListener(e -> {
            if (current < manager.size() - 1) {
                current++;
                displayQuestion();
            }
        });

        previousButton.addActionListener(e -> {
            if (current > 0) {
                current--;
                displayQuestion();
            }
        });

        addButton.addActionListener(e -> {
            String q = JOptionPane.showInputDialog("Enter Question");
            String a = JOptionPane.showInputDialog("Enter Answer");

            if (q != null && a != null) {
                manager.addFlashcard(new Flashcard(q, a));
                current = manager.size() - 1;
                displayQuestion();
            }
        });

        editButton.addActionListener(e -> {
            Flashcard card = manager.getFlashcard(current);

            String q = JOptionPane.showInputDialog("Edit Question", card.getQuestion());
            String a = JOptionPane.showInputDialog("Edit Answer", card.getAnswer());

            if (q != null && a != null) {
                card.setQuestion(q);
                card.setAnswer(a);
                displayQuestion();
            }
        });

        deleteButton.addActionListener(e -> {
            if (manager.size() > 0) {
                manager.deleteFlashcard(current);

                if (current > 0)
                    current--;

                if (manager.size() > 0)
                    displayQuestion();
                else {
                    questionLabel.setText("No Flashcards");
                    answerArea.setText("");
                }
            }
        });

        setVisible(true);
    }

    void displayQuestion() {
        questionLabel.setText(manager.getFlashcard(current).getQuestion());
        answerArea.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FlashcardQuizApp());
    }
}
