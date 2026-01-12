package com;
import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class AddRecipeDialog extends JDialog {

    private final JTextField titleField;
    private final JTextField categoryField;
    private final JTextField imageField;
    private final JTextField prepField;
    private final JTextField cookField;
    private final JTextArea ingArea;
    private final JTextArea stepsArea;

    private Recipe result;

    public AddRecipeDialog(Frame parent, Recipe edit) {
        super(parent, "Add Recipe", true);

        setSize(500, 650);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(8, 8));

        JPanel form = new JPanel();
        form.setLayout(new GridLayout(0, 1, 4, 4));
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        titleField = new JTextField();
        categoryField = new JTextField();
        imageField = new JTextField();
        prepField = new JTextField();
        cookField = new JTextField();
        ingArea = new JTextArea(6, 20);
        stepsArea = new JTextArea(6, 20);

        form.add(new JLabel("Title:"));
        form.add(titleField);
        form.add(new JLabel("Category:"));
        form.add(categoryField);

        form.add(new JLabel("Image path (e.g. images/veg_pulao.jpg):"));
        form.add(imageField);

        form.add(new JLabel("Prep time (minutes):"));
        form.add(prepField);
        form.add(new JLabel("Cook time (minutes):"));
        form.add(cookField);

        form.add(new JLabel("Ingredients (one per line):"));
        form.add(new JScrollPane(ingArea));

        form.add(new JLabel("Steps (one per line):"));
        form.add(new JScrollPane(stepsArea));

        JButton saveBtn = new JButton("Save");
        saveBtn.setBackground(new Color(0, 140, 0));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.addActionListener(e -> onSave());

        add(form, BorderLayout.CENTER);
        add(saveBtn, BorderLayout.SOUTH);

        if (edit != null) loadForEdit(edit);
    }
    private void loadForEdit(Recipe r) {
        titleField.setText(r.getTitle());
        categoryField.setText(r.getCategory());
        imageField.setText(r.getImagePath());
        prepField.setText(r.getPrepTime());
        cookField.setText(r.getCookTime());
        if (r.getIngredients() != null) {
            ingArea.setText(String.join("\n", r.getIngredients()));
        }
        if (r.getSteps() != null) {
            stepsArea.setText(String.join("\n", r.getSteps()));
        }
    }
    private void onSave() {
        try {
            Recipe r = new Recipe();
            r.setTitle(titleField.getText().trim());
            r.setCategory(categoryField.getText().trim());
            r.setImagePath(imageField.getText().trim());
            r.setPrepTime(prepField.getText().trim());
            r.setCookTime(cookField.getText().trim());
            r.setCalories(0); 

            List<String> ing = Arrays.stream(ingArea.getText().split("\n"))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
            r.setIngredients(ing);

            List<String> steps = Arrays.stream(stepsArea.getText().split("\n"))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
            r.setSteps(steps);
            result = r;
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
    public Recipe getResult() {
        return result;
    }
}