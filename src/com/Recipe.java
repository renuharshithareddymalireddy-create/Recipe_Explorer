package com;

import java.util.List;
public class Recipe {

    private String title;
    private String category;
    private String imagePath;
    private List<String> ingredients;
    private List<String> steps;

    private String prepTime;   
    private String cookTime;  
    private int calories;     

    private int rating;    
    private boolean favorite;  

    public Recipe() {}

    public Recipe(String title, String category, String imagePath,
                  List<String> ingredients, List<String> steps,
                  String prepTime, String cookTime, int calories) {
        this.title = title;
        this.category = category;
        this.imagePath = imagePath;
        this.ingredients = ingredients;
        this.steps = steps;
        this.prepTime = prepTime;
        this.cookTime = cookTime;
        this.calories = calories;
        this.rating = 0;
        this.favorite = false;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public List<String> getIngredients() { return ingredients; }
    public void setIngredients(List<String> ingredients) { this.ingredients = ingredients; }

    public List<String> getSteps() { return steps; }
    public void setSteps(List<String> steps) { this.steps = steps; }

    public String getPrepTime() { return prepTime; }
    public void setPrepTime(String prepTime) { this.prepTime = prepTime; }

    public String getCookTime() { return cookTime; }
    public void setCookTime(String cookTime) { this.cookTime = cookTime; }

    public int getCalories() { return calories; }
    public void setCalories(int calories) { this.calories = calories; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public boolean isFavorite() { return favorite; }
    public void setFavorite(boolean favorite) { this.favorite = favorite; }
}