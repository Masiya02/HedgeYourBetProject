import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JOptionPane;

import java.awt.GridLayout;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import java.util.Scanner;

public class HedgeYourBetUsingFile
        extends JFrame
        implements ActionListener {

    // File where previous score is stored
    private static final String SCORE_FILE =
        "previousScore.txt";

    // Current question
    private int questionNumber = 0;

    // Current score
    private int score = 0;

    // Previous score
    private int previousScore = 0;

    // GUI components
    private JLabel questionLabel;
    private JLabel previousScoreLabel;

    private JCheckBox answer1;
    private JCheckBox answer2;
    private JCheckBox answer3;

    private JButton submitButton;

    // Questions
    private String[] questions = {

        "1. Which programming language is commonly used for Android development?",

        "2. Which of the following is a database?",

        "3. Which data structure follows FIFO?",

        "4. What does CPU stand for?",

        "5. Which language is mainly used for styling web pages?"
    };

    // Answers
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
    private int[] correctAnswers = {

        0,
        0,
        0,
        0,
        0
    };

    public HedgeYourBetUsingFile() {

        // Read previous score
        previousScore = readPreviousScore();

        // Window
        setTitle("Hedge Your Bet Quiz");

        setSize(700, 450);

        setDefaultCloseOperation(
            JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        // Panel
        JPanel panel = new JPanel();

        panel.setLayout(
            new GridLayout(6, 1)
        );

        // Question
        questionLabel = new JLabel();

        // Previous score
        previousScoreLabel =
            new JLabel(
                "Previous Score: "
                + previousScore
            );

        // Checkboxes
        answer1 = new JCheckBox();
        answer2 = new JCheckBox();
        answer3 = new JCheckBox();

        // Button
        submitButton =
            new JButton("Submit Answer");

        submitButton.addActionListener(this);

        // Add components
        panel.add(questionLabel);

        panel.add(previousScoreLabel);

        panel.add(answer1);

        panel.add(answer2);

        panel.add(answer3);

        panel.add(submitButton);

        // Add panel to window
        add(panel);

        // Display first question
        displayQuestion();

        // Show window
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

        // Clear selections
        answer1.setSelected(false);

        answer2.setSelected(false);

        answer3.setSelected(false);
    }

    // Button clicked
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

        // Check correct answer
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

        // Add points
        score += points;

        // Show result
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

        // More questions?
        if (questionNumber < questions.length) {

            displayQuestion();

        }
        else {

            // Save score
            saveScore(score);

            // Show final result
            showFinalResult();
        }
    }

    // Final result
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
            + "Previous score: "
            + previousScore
            + "\n"
            + "Current score: "
            + score
            + " / 25\n\n"
            + message
            + "\n\n"
            + "Your score has been saved.",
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

    // Read previous score
    private int readPreviousScore() {

        File file =
            new File(SCORE_FILE);

        // First time playing
        if (!file.exists()) {

            return 0;
        }

        try {

            Scanner scanner =
                new Scanner(file);

            if (scanner.hasNextInt()) {

                int savedScore =
                    scanner.nextInt();

                scanner.close();

                return savedScore;
            }

            scanner.close();
        }
        catch (IOException e) {

            JOptionPane.showMessageDialog(
                this,
                "Could not read previous score."
            );
        }

        return 0;
    }

    // Save score to file
    private void saveScore(int scoreToSave) {

        try {

            FileWriter writer =
                new FileWriter(SCORE_FILE);

            writer.write(
                Integer.toString(scoreToSave)
            );

            writer.close();
        }
        catch (IOException e) {

            JOptionPane.showMessageDialog(
                this,
                "Could not save the score."
            );
        }
    }

    // Main method
    public static void main(String[] args) {

        new HedgeYourBetUsingFile();
    }
}