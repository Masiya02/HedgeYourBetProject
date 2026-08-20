import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JOptionPane;

import java.awt.GridLayout;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class HedgeYourBet extends JFrame implements ActionListener {

    // Current question number
    private int questionNumber = 0;

    // Total score
    private int score = 0;

    // GUI components
    private JLabel questionLabel;

    private JCheckBox answer1;
    private JCheckBox answer2;
    private JCheckBox answer3;

    private JButton submitButton;

    // Five questions
    private String[] questions = {

        "1. Which programming language is commonly used for Android development?",

        "2. Which of the following is a database?",

        "3. Which data structure follows FIFO?",

        "4. What does CPU stand for?",

        "5. Which language is mainly used for styling web pages?"
    };

    // Three answers for each question
    private String[][] answers = {

        {"Java", "HTML", "CSS"},

        {"MongoDB", "Java", "Windows"},

        {"Queue", "Stack", "Tree"},

        {
            "Central Processing Unit",
            "Computer Personal Unit",
            "Central Program Utility"
        },

        {"CSS", "Java", "Python"}
    };

    // Correct answer positions
    // 0 = first answer
    // 1 = second answer
    // 2 = third answer
    private int[] correctAnswers = {

        0,  // Question 1
        0,  // Question 2
        0,  // Question 3
        0,  // Question 4
        0   // Question 5
    };

    public HedgeYourBet() {

        // Window title
        setTitle("Hedge Your Bet Quiz");

        // Window size
        setSize(700, 400);

        // Close program when X is clicked
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Center the window
        setLocationRelativeTo(null);

        // Create panel
        JPanel panel = new JPanel();

        // 5 rows, 1 column
        panel.setLayout(new GridLayout(5, 1));

        // Question label
        questionLabel = new JLabel();

        // Checkboxes
        answer1 = new JCheckBox();
        answer2 = new JCheckBox();
        answer3 = new JCheckBox();

        // Submit button
        submitButton = new JButton("Submit Answer");

        // Listen for button clicks
        submitButton.addActionListener(this);

        // Add components
        panel.add(questionLabel);
        panel.add(answer1);
        panel.add(answer2);
        panel.add(answer3);
        panel.add(submitButton);

        // Add panel to window
        add(panel);

        // Display first question
        displayQuestion();

        // Display window
        setVisible(true);
    }

    // Display current question
    private void displayQuestion() {

        questionLabel.setText(
            questions[questionNumber]
        );

        answer1.setText(
            answers[questionNumber][0]
        );

        answer2.setText(
            answers[questionNumber][1]
        );

        answer3.setText(
            answers[questionNumber][2]
        );

        // Clear previous selections
        answer1.setSelected(false);
        answer2.setSelected(false);
        answer3.setSelected(false);
    }

    // Runs when Submit Answer is clicked
    @Override
    public void actionPerformed(ActionEvent e) {

        // Count selected answers
        int selectedCount = 0;

        if (answer1.isSelected()) {
            selectedCount++;
        }

        if (answer2.isSelected()) {
            selectedCount++;
        }

        if (answer3.isSelected()) {
            selectedCount++;
        }

        // Check if correct answer was selected
        boolean correctAnswerSelected = false;

        if (correctAnswers[questionNumber] == 0
                && answer1.isSelected()) {

            correctAnswerSelected = true;
        }

        if (correctAnswers[questionNumber] == 1
                && answer2.isSelected()) {

            correctAnswerSelected = true;
        }

        if (correctAnswers[questionNumber] == 2
                && answer3.isSelected()) {

            correctAnswerSelected = true;
        }

        // Calculate points
        int points = 0;

        if (correctAnswerSelected) {

            if (selectedCount == 1) {

                points = 5;

            }
            else if (selectedCount == 2) {

                points = 2;

            }
            else if (selectedCount == 3) {

                points = 1;
            }
        }

        // Add points to total
        score += points;

        // Show points earned
        JOptionPane.showMessageDialog(
            this,
            "You selected "
            + selectedCount
            + " answer(s).\n"
            + "Points earned: "
            + points
        );

        // Move to next question
        questionNumber++;

        // Check if more questions remain
        if (questionNumber < questions.length) {

            displayQuestion();

        }
        else {

            showFinalResult();
        }
    }

    // Display final score
    private void showFinalResult() {

        String message;

        if (score > 21) {

            message = "Fantastic!";

        }
        else if (score > 15) {

            message = "Very good";

        }
        else {

            message = "OK";
        }

        JOptionPane.showMessageDialog(
            this,
            "Quiz completed!\n\n"
            + "Your final score is: "
            + score
            + " / 25\n\n"
            + message,
            "Final Result",
            JOptionPane.INFORMATION_MESSAGE
        );

        // Disable button
        submitButton.setEnabled(false);

        // Disable checkboxes
        answer1.setEnabled(false);
        answer2.setEnabled(false);
        answer3.setEnabled(false);
    }

    // Main method
    public static void main(String[] args) {

        new HedgeYourBet();
    }
}