package com.AddSub;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class MathQuizGame extends JFrame implements ActionListener {

    private JLabel questionLabel;
    private JTextField answerField;
    private JButton submitButton;
    private JLabel resultLabel;

    private int num1, num2, correctAnswer;
    private int score = 0;

    private Random random = new Random();

    public MathQuizGame() {

        setTitle("Simple Math Quiz");
        setSize(350,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        questionLabel = new JLabel();
        generateQuestion();

        answerField = new JTextField(10);

        submitButton = new JButton("Submit");
        submitButton.addActionListener(this);

        resultLabel = new JLabel("Score: 0");

        add(questionLabel);
        add(answerField);
        add(submitButton);
        add(resultLabel);

        setVisible(true);
    }

    public void generateQuestion() {

        num1 = random.nextInt(20);
        num2 = random.nextInt(20);

        if(random.nextBoolean()) {
            correctAnswer = num1 + num2;
            questionLabel.setText(num1 + " + " + num2 + " = ?");
        } else {
            correctAnswer = num1 - num2;
            questionLabel.setText(num1 + " - " + num2 + " = ?");
        }
    }

    public void actionPerformed(ActionEvent e) {

        try {
            int userAnswer = Integer.parseInt(answerField.getText());

            if(userAnswer == correctAnswer) {
                score++;
                resultLabel.setText("Correct! Score: " + score);
            } else {
                resultLabel.setText("Wrong! Score: " + score);
            }

            answerField.setText("");
            generateQuestion();

        } catch(Exception ex) {
            resultLabel.setText("Enter valid number!");
        }
    }

    public static void main(String[] args) {
        new MathQuizGame();
    }
}