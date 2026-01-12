package com;

import javax.swing.*;
import java.awt.*;

public class RecipeDetailPage extends JFrame {

    private final JLabel[] starLabels = new JLabel[5];
    private final JLabel favLabel;

    public RecipeDetailPage(MainUI parent, Recipe recipe) {

        setTitle(recipe.getTitle());
        setSize(900, 750);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ==== TOP BAR ====
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton back = new JButton("← Back");
        back.setFont(new Font("Arial", Font.BOLD, 16));
        back.addActionListener(e -> {
            parent.setVisible(true);
            
            dispose();
        });

        JLabel title = new JLabel(recipe.getTitle(), SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));

        favLabel = new JLabel(recipe.isFavorite() ? "♥" : "♡");
        favLabel.setFont(new Font("Arial", Font.BOLD, 28));
        favLabel.setForeground(Color.RED);
        favLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        favLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                recipe.setFavorite(!recipe.isFavorite());
                favLabel.setText(recipe.isFavorite() ? "♥" : "♡");
                RecipeManager.saveAll();
            }
        });

        topBar.add(back, BorderLayout.WEST);
        topBar.add(title, BorderLayout.CENTER);
        topBar.add(favLabel, BorderLayout.EAST);

        add(topBar, BorderLayout.NORTH);

        // ==== CENTER PANEL ====
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        centerPanel.setBackground(Color.WHITE);

        // Time + calories
        String timeText = recipe.getPrepTime() + " prep • " + recipe.getCookTime() + " cook";
        JLabel timeLabel = new JLabel(timeText, SwingConstants.CENTER);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        timeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        String calText = (recipe.getCalories() > 0)
                ? recipe.getCalories() + " kcal"
                : "Calories: will be estimated";
        JLabel calLabel = new JLabel(calText, SwingConstants.CENTER);
        calLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        calLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Image
        JLabel img = new JLabel();
        img.setAlignmentX(Component.CENTER_ALIGNMENT);
        img.setHorizontalAlignment(SwingConstants.CENTER);
        img.setIcon(ImageUtil.loadScaled(recipe.getImagePath(), 700, 320));

        // Stars
        JPanel starPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        starPanel.setBackground(Color.WHITE);
        for (int i = 0; i < 5; i++) {
            JLabel star = new JLabel("★");
            star.setFont(new Font("Arial", Font.BOLD, 30));
            star.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            final int ratingValue = i + 1;
            star.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    recipe.setRating(ratingValue);
                    updateStars(recipe);
                    RecipeManager.saveAll();
                }
            });
            starLabels[i] = star;
            starPanel.add(star);
        }
        updateStars(recipe);

        // Ingredients + steps
        JTextArea ing = new JTextArea();
        ing.setEditable(false);
        ing.setFont(new Font("Arial", Font.PLAIN, 14));
        ing.append("Ingredients:\n\n");
        if (recipe.getIngredients() != null) {
            for (String s : recipe.getIngredients()) {
                ing.append("• " + s + "\n");
            }
        }

        JTextArea steps = new JTextArea();
        steps.setEditable(false);
        steps.setFont(new Font("Arial", Font.PLAIN, 14));
        steps.append("Preparation Steps:\n\n");
        if (recipe.getSteps() != null) {
            int i = 1;
            for (String s : recipe.getSteps()) {
                steps.append(i++ + ". " + s + "\n\n");
            }
        }

        JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 15, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        bottomPanel.add(new JScrollPane(ing));
        bottomPanel.add(new JScrollPane(steps));

        centerPanel.add(timeLabel);
        centerPanel.add(calLabel);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(img);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(starPanel);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(bottomPanel);

        add(new JScrollPane(centerPanel), BorderLayout.CENTER);

        setVisible(true);
    }

    private void updateStars(Recipe recipe) {
        int rating = recipe.getRating();
        for (int i = 0; i < 5; i++) {
            starLabels[i].setForeground(i < rating ? Color.ORANGE : Color.LIGHT_GRAY);
        }
    }
}