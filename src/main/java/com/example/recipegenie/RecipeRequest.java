package com.example.recipegenie;

import java.util.List;

/**
 * This class is a Plain Old Java Object (POJO) that represents the structure
 * of the JSON data sent from the frontend. Spring Boot's Jackson library
 * automatically maps the incoming JSON fields to the private fields in this class.
 * This process is called deserialization.
 */
public class RecipeRequest {
    // Fields to capture data from the frontend form
    private String type;        // Can be "search" or "ingredient"
    private String query;       // The search term if type is "search"
    private String ingredients; // The list of ingredients if type is "ingredient"
    private String difficulty;  // e.g., "Uncle Roger", "Sanjeev Kapoor", "Gordon Ramsay"
    private String preferences; // e.g., "less spicy"
    private String allergies;   // e.g., "peanuts"
    private List<String> diets; // e.g., ["Veg", "Keto"]
    private String language;    // <-- ADDED: Selected language

    // Getters and Setters are essential for the Jackson library to be able to
    // create an instance of this class and populate its fields.

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getPreferences() {
        return preferences;
    }

    public void setPreferences(String preferences) {
        this.preferences = preferences;
    }

    public String getAllergies() {
        return allergies;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    public List<String> getDiets() {
        return diets;
    }

    public void setDiets(List<String> diets) {
        this.diets = diets;
    }
    
    // NEW: Getter and Setter for language
    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
}