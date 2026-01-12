package com;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class RecipeManager {

    private static final String FILE_PATH = "data/recipes.json";

    private static List<Recipe> allRecipes = new ArrayList<>();
    private static boolean loaded = false;

    public RecipeManager() {
        if (!loaded) {
            loadRecipes();
            loaded = true;
        }
    }

    public List<Recipe> getAll() {
        return allRecipes;
    }

    public void addRecipe(Recipe r) {
        allRecipes.add(r);
        saveAll();
    }

    public List<String> getCategories() {
        Set<String> set = new LinkedHashSet<>();
        for (Recipe r : allRecipes) {
            if (r.getCategory() != null && !r.getCategory().isEmpty()) {
                set.add(r.getCategory());
            }
        }
        return new ArrayList<>(set);
    }

    private void loadRecipes() {
        try {
            if (!Files.exists(Paths.get(FILE_PATH))) {
                saveAll(); 
                return;
            }

            Gson gson = new Gson();
            Type listType = new TypeToken<List<Recipe>>() {}.getType();

            try (FileReader reader = new FileReader(FILE_PATH)) {
                List<Recipe> list = gson.fromJson(reader, listType);
                if (list != null) {
                    allRecipes = list;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void saveAll() {
        try {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            try (FileWriter writer = new FileWriter(FILE_PATH)) {
                gson.toJson(allRecipes, writer);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}