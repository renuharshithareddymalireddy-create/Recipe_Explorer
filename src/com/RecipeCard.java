package com;
import javax.swing.*;
import java.awt.*;
import java.util.List;
public class RecipeCard extends JPanel {
    private final MainUI parent;
    private final Recipe recipe;
    private final JLabel[] starLabels = new JLabel[5];
    private final JLabel heartLabel;

    public RecipeCard(MainUI parent, Recipe recipe) {
        this.parent = parent;
        this.recipe = recipe;

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createLineBorder(new Color(210, 210, 210)));
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(360, 220));

        // IMAGE
        JLabel imgLabel = new JLabel();
        imgLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imgLabel.setPreferredSize(new Dimension(320, 150));
        imgLabel.setIcon(ImageUtil.loadScaled(recipe.getImagePath(), 320, 150));
        add(imgLabel, BorderLayout.NORTH);

        // CENTER: title + time + calories + small ingredients + stars
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(Color.WHITE);
        center.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));

        JLabel titleLabel = new JLabel(recipe.getTitle());
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        center.add(titleLabel);

        String timeText = recipe.getPrepTime() + " prep • " + recipe.getCookTime() + " cook";
        JLabel timeLabel = new JLabel(timeText);
        timeLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        timeLabel.setForeground(Color.DARK_GRAY);
        center.add(timeLabel);

        String calText = (recipe.getCalories() > 0)
                ? recipe.getCalories() + " kcal"
                : "Calories: will be estimated";
        JLabel calLabel = new JLabel(calText);
        calLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        calLabel.setForeground(new Color(80, 80, 80));
        center.add(calLabel);

        // ingredients preview
        String ingPrev = buildIngredientPreview(recipe.getIngredients());
        if (!ingPrev.isEmpty()) {
            JLabel ingLabel = new JLabel("Ingredients: " + ingPrev);
            ingLabel.setFont(new Font("Arial", Font.PLAIN, 11));
            ingLabel.setForeground(new Color(100, 100, 100));
            center.add(ingLabel);
        }
        
        JPanel starsRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));
        starsRow.setBackground(Color.WHITE);
        for (int i = 0; i < 5; i++) {
            JLabel s = new JLabel("★");
            s.setFont(new Font("Arial", Font.BOLD, 14));
            starLabels[i] = s;
            starsRow.add(s);
        }
        updateStars();
        center.add(starsRow);
        add(center, BorderLayout.CENTER);

        // BOTTOM: heart + View button
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(Color.WHITE);
        bottom.setBorder(BorderFactory.createEmptyBorder(0, 10, 6, 10));

        heartLabel = new JLabel(recipe.isFavorite() ? "♥" : "♡");
        heartLabel.setFont(new Font("Arial", Font.BOLD, 20));
        heartLabel.setForeground(Color.RED);
        heartLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        heartLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                recipe.setFavorite(!recipe.isFavorite());
                heartLabel.setText(recipe.isFavorite() ? "♥" : "♡");
                RecipeManager.saveAll();
            }
        });

        JButton viewBtn = new JButton("View");
        viewBtn.setBackground(new Color(0, 140, 0));
        viewBtn.setForeground(Color.WHITE);
        viewBtn.addActionListener(e -> parent.openDetailPage(recipe));

        bottom.add(heartLabel, BorderLayout.WEST);
        bottom.add(viewBtn, BorderLayout.EAST);

        add(bottom, BorderLayout.SOUTH);
    }
    private String buildIngredientPreview(List<String> list) {
        if (list == null || list.isEmpty()) return "";
        int n = Math.min(3, list.size());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) sb.append(", ");
            sb.append(list.get(i));
        }
        if (list.size() > n) sb.append("...");
        return sb.toString();
    }
    private void updateStars() {
        int rating = recipe.getRating();
        for (int i = 0; i < 5; i++) {
            starLabels[i].setForeground(i < rating ? new Color(255, 140, 0) : Color.LIGHT_GRAY);
        }
    }
}