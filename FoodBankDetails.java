/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package benita.oops.benitaca;

import static benita.oops.benitaca.FoodBankApp.foodBanks;
import java.util.ArrayList;

/**
 *
 * @author benit
 */
public class FoodBankDetails {

    // Variables
    private String foodBankName;
    private String address;
    private String openingHours;
    private String dietaryOptions;

    // Constructor
    public FoodBankDetails(String name, String location, String hours, String diet) {

        foodBankName = name;
        address = location;
        openingHours = hours;
        dietaryOptions = diet;

        FoodBankDetailsGUI FoodBankDetailsObj = new FoodBankDetailsGUI();

        FoodBankDetailsObj.setVisible(
                true);

        //all food banks 
        //Food Banks
        foodBanks.addFoodBank(
                new FoodBankDetails(
                        "Food Cloud",
                        "Tallaght, Dublin 24",
                        "Monday-Thursday 8:30am - 4pm , Friday 8:30am - 3pm",
                        "Vegan, Vegetarian and Gluten-Free options available"
                ));

        foodBanks.addFoodBank(
                new FoodBankDetails(
                        "Islamic Relief Ireland",
                        " Clanbrassil Street Lower, Wood Quey, Dublin",
                        "Monday-Friday 10am - 3pm",
                        "Halal"
                ));

        foodBanks.addFoodBank(
                new FoodBankDetails(
                        "Focus Ireland Coffee Shop",
                        "Dublin 2",
                        "Check opening hours",
                        "Vegan, Vegetarian and Gluten-Free options available"
                ));

        foodBanks.addFoodBank(
                new FoodBankDetails(
                        "Crosscare Portland Cafe",
                        "Dublin 1",
                        "Monday-Friday",
                        "Vegan, Vegetarian and Gluten-Free options available"
                ));

        foodBanks.addFoodBank(
                new FoodBankDetails(
                        "Mendicity Institution",
                        "Dublin 8",
                        "Check opening hours",
                        "Vegan, Vegetarian and Gluten-Free options available"
                ));

    }

    // setters
    public void setFoodBankName(String name) {
        foodBankName = name;
    }

    public void setAddress(String location) {
        address = location;
    }

    public void setOpeningHours(String hours) {
        openingHours = hours;
    }

    public void setDietaryOptions(String diet) {
        dietaryOptions = diet;
    }

    // getters
    public String getFoodBankName() {
        return foodBankName;
    }

    public String getAddress() {
        return address;
    }

    public String getOpeningHours() {
        return openingHours;
    }

    public String getDietaryOptions() {
        return dietaryOptions;
    }

    // Display food bank information
    public String toString() {

        return "Food Bank Name: " + foodBankName + "Address: " + address + "Opening Hours: " + openingHours + "Dietary Options: " + dietaryOptions;
    }

}
