package com;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class CaloriesUtil {
    private static final Map<String, Integer> BASE_CALORIES = new HashMap<>();
    static {
        BASE_CALORIES.put("rice", 220);
        BASE_CALORIES.put("biryani", 520);
        BASE_CALORIES.put("pulao", 380);
        BASE_CALORIES.put("paneer", 420);
        BASE_CALORIES.put("chicken", 540);
        BASE_CALORIES.put("egg", 180);
        BASE_CALORIES.put("potato", 160);
        BASE_CALORIES.put("aloo", 160);
        BASE_CALORIES.put("wrap", 380);
        BASE_CALORIES.put("pasta", 450);
        BASE_CALORIES.put("upma", 280);
        BASE_CALORIES.put("idli", 220);
        BASE_CALORIES.put("dosa", 350);
        BASE_CALORIES.put("paratha", 400);
        BASE_CALORIES.put("sandwich", 320);       
    }
    public static int estimateCalories(Recipe recipe) {
        if (recipe == null) return 0;
        int total = 0;      
        String title = recipe.getTitle() == null ? "" : recipe.getTitle().toLowerCase();
        total += caloriesFromText(title);
        List<String> ingredients = recipe.getIngredients();
        if (ingredients != null) {
            for (String ing : ingredients) {
                if (ing == null) continue;
                total += caloriesFromText(ing.toLowerCase());
            }
        }
        if (total == 0) {
            total = 200; 
        }
        return total;
    }
    private static int caloriesFromText(String text) {
        int cals = 0;
        for (Map.Entry<String, Integer> e : BASE_CALORIES.entrySet()) {
            if (text.contains(e.getKey())) {
                cals += e.getValue();
            }
        }
        return cals;
    }
    public static void fillMissingCalories(List<Recipe> recipes) {
        if (recipes == null) return;
        boolean changed = false;
        for (Recipe r : recipes) {
            if (r != null && r.getCalories() <= 0) {
                r.setCalories(estimateCalories(r));
                changed = true;
            }
        }
    }
}