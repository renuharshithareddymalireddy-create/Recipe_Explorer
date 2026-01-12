package com;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;
public class MainUI extends JFrame {

    private RecipeManager manager;
    private List<Recipe> allRecipes;

    private JPanel cardsPanel;
    private JScrollPane cardsScroll;
    private JLabel statusLabel;

    private JTextField searchField;
    private JComboBox<String> categoryBox;
    private JComboBox<String> minRatingBox;
    private JTextField maxTimeField;

    public MainUI() {
        super("Recipe Explorer");

        manager = new RecipeManager();
        allRecipes = manager.getAll();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1200, 750);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        initTopBar();
        initCenterArea();

        refreshCategoryBox();
        refreshCards();
    }

    // ---------- TOP AREA (search + filters) ----------
    private void initTopBar() {
        JPanel top = new JPanel();
        top.setLayout(new BorderLayout(5, 5));
        top.setBorder(BorderFactory.createEmptyBorder(8, 8, 4, 8));

        // SEARCH + BUTTONS
        searchField = new JTextField();
        JButton searchBtn = new JButton("Search");
        JButton addBtn = new JButton("Add Recipe");

        JPanel rightBtns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        rightBtns.add(searchBtn);
        rightBtns.add(addBtn);

        top.add(searchField, BorderLayout.CENTER);
        top.add(rightBtns, BorderLayout.EAST);

        searchBtn.addActionListener(e -> refreshCards());
        searchField.addActionListener(e -> refreshCards());

        addBtn.addActionListener(e -> {
            AddRecipeDialog dlg = new AddRecipeDialog(this, null);
            dlg.setVisible(true);
            Recipe r = dlg.getResult();
            if (r != null) {
                manager.addRecipe(r);
                allRecipes = manager.getAll();
                refreshCategoryBox();
                refreshCards();
            }
        });

        // FILTER BAR UNDER SEARCH
        JPanel filterBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));

        categoryBox = new JComboBox<>();
        minRatingBox = new JComboBox<>(new String[]{"Any", "1+", "2+", "3+", "4+", "5"});
        maxTimeField = new JTextField(5);
        maxTimeField.setText("0"); // 0 = no limit

        filterBar.add(new JLabel("Category:"));
        filterBar.add(categoryBox);

        filterBar.add(new JLabel("Min Rating:"));
        filterBar.add(minRatingBox);

        filterBar.add(new JLabel("Max Time (min):"));
        filterBar.add(maxTimeField);

        
        categoryBox.addActionListener(e -> refreshCards());
        minRatingBox.addActionListener(e -> refreshCards());
        maxTimeField.addActionListener(e -> refreshCards());
        JPanel topWrapper = new JPanel(new BorderLayout(0, 4));
        topWrapper.add(top, BorderLayout.NORTH);
        topWrapper.add(filterBar, BorderLayout.SOUTH);
        add(topWrapper, BorderLayout.NORTH);
    }

    // ---------- CENTER AREA (categories + cards + status) ----------
    private void initCenterArea() {
        // Left categories list (buttons)
        JPanel categoryPanel = new JPanel();
        categoryPanel.setLayout(new BoxLayout(categoryPanel, BoxLayout.Y_AXIS));
        categoryPanel.setBorder(BorderFactory.createTitledBorder("Categories"));
        categoryPanel.setPreferredSize(new Dimension(150, 0));

        add(categoryPanel, BorderLayout.WEST);
        
        // Cards panel
        cardsPanel = new JPanel();
        cardsPanel.setLayout(new BoxLayout(cardsPanel, BoxLayout.Y_AXIS));
        cardsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        cardsScroll = new JScrollPane(cardsPanel);
        cardsScroll.getVerticalScrollBar().setUnitIncrement(18);
        add(cardsScroll, BorderLayout.CENTER);
        
        // Status bar
        statusLabel = new JLabel("Showing 0 recipes");
        statusLabel.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
        add(statusLabel, BorderLayout.SOUTH);
        categoryPanel.removeAll();
        JButton allBtn = new JButton("All Recipes");
        allBtn.addActionListener(e -> {
            categoryBox.setSelectedItem("All");
            refreshCards();
        });
        categoryPanel.add(allBtn);

        for (String cat : manager.getCategories()) {
            JButton b = new JButton(cat);
            b.addActionListener(e -> {
                categoryBox.setSelectedItem(cat);
                refreshCards();
            });
            categoryPanel.add(b);
        }
    }
    
    // ---------- CATEGORY COMBO CONTENT ----------
    private void refreshCategoryBox() {
        categoryBox.removeAllItems();
        categoryBox.addItem("All");
        for (String cat : manager.getCategories()) {
            categoryBox.addItem(cat);
        }
        categoryBox.setSelectedItem("All");
    }
    
    // ---------- MAIN FILTER + CARD BUILD ----------
    private void refreshCards() {
        String text = searchField.getText().trim().toLowerCase();
        String selectedCategory = (String) categoryBox.getSelectedItem();
        String ratingVal = (String) minRatingBox.getSelectedItem();
        int minRating = 0;
        if (ratingVal != null && !ratingVal.equals("Any")) {
            minRating = Integer.parseInt(ratingVal.substring(0, 1));
        }
        int maxTime = parseIntSafe(maxTimeField.getText().trim());
        final String fText = text;
        final String fCat = selectedCategory;
        final int fMinRating = minRating;
        final int fMaxTime = maxTime;
        List<Recipe> filtered = allRecipes.stream()
                .filter(r -> {
                    // category filter
                    if (fCat != null && !"All".equalsIgnoreCase(fCat)) {
                        if (r.getCategory() == null ||
                                !r.getCategory().equalsIgnoreCase(fCat)) {
                            return false;
                        }
                    }
                   
                    // rating filter
                    if (r.getRating() < fMinRating) return false;

                    // time filter
                    if (fMaxTime > 0) {
                        int total = parseIntSafe(r.getPrepTime()) +
                                    parseIntSafe(r.getCookTime());
                        if (total == 0 || total > fMaxTime) return false;
                    }

                    // text search: title, category, ingredients
                    if (!fText.isEmpty()) {
                        boolean match = false;
                        if (r.getTitle() != null &&
                                r.getTitle().toLowerCase().contains(fText)) match = true;

                        if (!match && r.getCategory() != null &&
                                r.getCategory().toLowerCase().contains(fText)) match = true;

                        if (!match && r.getIngredients() != null &&
                                r.getIngredients().stream()
                                        .anyMatch(s -> s.toLowerCase().contains(fText))) match = true;

                        if (!match) return false;
                    }
                    return true;
                })
                .collect(Collectors.toList());
        cardsPanel.removeAll();
        for (Recipe r : filtered) {
            JPanel wrapper = new JPanel(new BorderLayout());
            wrapper.setBackground(Color.WHITE);
            wrapper.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(230, 230, 230)),
                    BorderFactory.createEmptyBorder(6, 6, 6, 6)
            ));
            RecipeCard card = new RecipeCard(this, r);
            wrapper.add(card, BorderLayout.CENTER);
            cardsPanel.add(wrapper);
            cardsPanel.add(Box.createVerticalStrut(10));
        }
        cardsPanel.revalidate();
        cardsPanel.repaint();
        statusLabel.setText("Showing " + filtered.size() +
                " of " + allRecipes.size() + " recipes");
    }
    private int parseIntSafe(String s) {
        if (s == null || s.trim().isEmpty()) return 0;
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    // ----------  RecipeCard ----------
    public void openDetailPage(Recipe recipe) {
        new RecipeDetailPage(this, recipe);
        this.setVisible(false);
    }

    // ---------- MAIN ----------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainUI().setVisible(true));
    }
}