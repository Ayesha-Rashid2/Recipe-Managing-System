import java.util.ArrayList;

public class ProjectOneTester {
    /**
     * This Program is serves as a Recipe Creator, Manager, and Sorter Program which enables users to create, store and organize their own recipes.
     * The Recipe Class serves as a base containing attributes like a name, ingrediants, prep & cook time, along with methods that count the calories of a recipe based on the ingrediants.
     * Additionally, the recipe class also contains method that can help filter recipes based on a certain ingrediant called containsIngrediants().
     * Extending Recipe, the SpecialRecipe class introduces special occasion and cuisine, with additional methods such as isHolidayRecipe(), isTimeConsuming(), and is lowCalorie()
     * Both classes Override toString() to implement a neat way to organize, and Equals() to compare if two recipes are equal to eachother.
     * Recipe, and inheritly, SpecialRecipe implement Comparable by comparing the calories of two different recipes.
     * Both classes ensure encapsulation through private attributes with getter and setter methods, while constructors allow different levels of initialization.
     * The program enhances recipe management by enabling ingredient-based searches, calorie counting, and sorting by time, cuisine, or occasion.
     */
    
     public static void main(String[] args) {
        ArrayList <String> ingdre1 = new ArrayList <String>();
        ArrayList <String> ingdre2 = new ArrayList <String>();

        ingdre1.add("Flour"); ingdre1.add("Sugar"); ingdre1.add("Butter"); ingdre1.add("Milk"); ingdre1.add("Salt"); ingdre1.add("Egg"); ingdre1.add("Egg");
        ingdre2.add("Heavy Cream"); ingdre2.add("Sugar"); ingdre2.add("Butter"); ingdre2.add("Cream Cheese"); ingdre2.add("Vanilla Extract"); ingdre2.add("Egg"); ingdre2.add("Graham Crackers");

        Recipe pancake = new Recipe("Pancake", ingdre1, 5, 5);
        SpecialRecipe cheeseCake = new SpecialRecipe("CheeseCake", ingdre2, 15, 60, "Unknown", "Birthday");

        //Recipe Methods
        System.out.println("Recipe Methods:");
        System.out.println(pancake.toString());
        System.out.println(pancake.containsIngredient("Flour"));
        System.out.println(pancake.equals(cheeseCake));
        System.out.println(pancake.countCalories());
        System.out.println(pancake.countCalories());
        System.out.println(pancake.compareTo(cheeseCake));
        System.out.println("\n");


        //Special Recipe Methods
        System.out.println(cheeseCake.toString());
        System.out.println(cheeseCake.isHolidayRecipe());
        System.out.println(cheeseCake.isTimeConsuming());
        System.out.println(cheeseCake.isLowCalorie(1500));
        System.out.println(cheeseCake.equals(cheeseCake));
        System.out.println(cheeseCake.equals(pancake));

    }
}
