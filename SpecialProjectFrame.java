/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.specialproject;


import javax.swing.*;
import java.awt.*;

public class SpecialProjectFrame extends JFrame {

    
    private JTextArea inputArea;
    private JTextField removeField;
    private JLabel palindromeResultLabel;

    public SpecialProjectFrame() {
      
        setTitle("Rabaya, Jozef Benedict, L. Special Project");
        setSize(600, 500); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setLayout(new BorderLayout(10, 10)); 

        inputArea = new JTextArea();
        inputArea.setLineWrap(true); 
        inputArea.setWrapStyleWord(true);
        
        JScrollPane scrollPane = new JScrollPane(inputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Input Text"));
        add(scrollPane, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new GridLayout(3, 2, 10, 10)); 
        controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton btnReverse = new JButton("Reverse");
        JButton btnTrim = new JButton("Trim Text");
        JButton btnUpper = new JButton("Uppercase");
        JButton btnLower = new JButton("Lowercase");

        JPanel removePanel = new JPanel(new BorderLayout(5, 0));
        removeField = new JTextField();
        JButton btnRemove = new JButton("Remove");
        removePanel.add(new JLabel("Text to remove: "), BorderLayout.WEST);
        removePanel.add(removeField, BorderLayout.CENTER);
        removePanel.add(btnRemove, BorderLayout.EAST);
        removePanel.setBorder(BorderFactory.createTitledBorder("Remove Tool"));

        JPanel palindromePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnPalindrome = new JButton("isPalindrome");
        palindromeResultLabel = new JLabel("Result: ");
        palindromeResultLabel.setFont(new Font("Arial", Font.BOLD, 12));
        palindromePanel.add(btnPalindrome);
        palindromePanel.add(palindromeResultLabel);
        palindromePanel.setBorder(BorderFactory.createTitledBorder("Palindrome Check"));

        controlPanel.add(btnReverse);
        controlPanel.add(btnTrim);
        controlPanel.add(btnUpper);
        controlPanel.add(btnLower);
        controlPanel.add(removePanel);
        controlPanel.add(palindromePanel);

        add(controlPanel, BorderLayout.SOUTH);


        btnReverse.addActionListener(e -> {
            String original = inputArea.getText();
            StringBuilder sb = new StringBuilder(original);
            inputArea.setText(sb.reverse().toString());
        });

        btnTrim.addActionListener(e -> {
            String original = inputArea.getText();
            inputArea.setText(original.replaceAll("\\s", ""));
        });

        btnUpper.addActionListener(e -> {
            inputArea.setText(inputArea.getText().toUpperCase());
        });

        btnLower.addActionListener(e -> {
            inputArea.setText(inputArea.getText().toLowerCase());
        });

        btnRemove.addActionListener(e -> {
            String toRemoveText = removeField.getText();
            String original = inputArea.getText();
            if (!toRemoveText.isEmpty()) {
                inputArea.setText(original.replace(toRemoveText, ""));
            }
        });

        btnPalindrome.addActionListener(e -> {
            String original = inputArea.getText();
            String cleanText = original.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
            String reversedText = new StringBuilder(cleanText).reverse().toString();

            if (cleanText.isEmpty()) {
                palindromeResultLabel.setText("Result: Input is empty");
                palindromeResultLabel.setForeground(Color.BLACK);
            } else if (cleanText.equals(reversedText)) {
                palindromeResultLabel.setText("Result: True");
                palindromeResultLabel.setForeground(new Color(0, 128, 0)); 
            } else {
                palindromeResultLabel.setText("Result: False");
                palindromeResultLabel.setForeground(Color.RED); 
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SpecialProjectFrame frame = new SpecialProjectFrame();
            frame.setVisible(true);
        });
    }
}