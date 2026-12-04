/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FoodAllergy.foodallergies;

/**
 *
 * @author user
 */
public class FoodItem {
    
     // Attributes
    private String foodName;
    private String category;
    private String ingredients;

    // Constructor
    public FoodItem(String foodName, String category, String ingredients) {
        this.foodName = foodName;
        this.category = category;
        this.ingredients = ingredients;
    }

    // Getters
    public String getFoodName() {
        return foodName;
    }

    public String getCategory() {
        return category;
    }

    public String getIngredients() {
        return ingredients;
    }

    // Setters
    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }
}
   
