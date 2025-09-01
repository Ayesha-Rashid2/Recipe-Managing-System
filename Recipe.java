import java.util.ArrayList;

public class Recipe implements Comparable<Recipe> {
    // Private Instance Variables
    private String name;
    private ArrayList <String> ingrediants; // Java Collection (3 marks) 
    private int prepTime;
    private int cookTime;
    private double calories;

    //Regular Constructor (3 marks)
    public Recipe(String name, ArrayList <String> ingrediants, int prepTime, int cookTime) {
        this.name = name; this.ingrediants = ingrediants; this.prepTime = prepTime; this.cookTime = cookTime;
    }

    //Overloading the constructor incase the user does not supply a name for the Recipe 
    public Recipe(ArrayList <String> ingrediants, int prepTime, int cookTime) {
        this.name = "Unknown"; this.ingrediants = ingrediants; this.prepTime = prepTime; this.cookTime = cookTime;
    }
    //Overloading the Constructor incase the user does not supply Prep & Cook time
    public Recipe(String name, ArrayList <String> ingrediants) {
        this.name = name; this.ingrediants = ingrediants; this.prepTime = 0; this.cookTime = 0;
    }

    //Setters: (Mutators/Accessors 3 marks)
    public void setName(String n) { name = n; } 
    public void setPrepTime(int p) { prepTime = p; } 
    public void setCookTime(int c) { cookTime = c; }
    public void setIngrediants(ArrayList <String> i) { ingrediants = i; }

    //Getters: (Mutators/Accessors 3 marks)
    public String getName() { return name; }
    public int getTotalTime() { return prepTime + cookTime; }
    public int getPrepTime() { return prepTime; }
    public int getCookTime() { return cookTime; }
    public ArrayList <String> getIngrediants() { return ingrediants; }


    //Methods: 

    // This method checks if a recipe contains a certain ingrediant by name. This should overall help filter and search
    public boolean containsIngredient(String ingredientName) {
        for (int i = 0; ingrediants.size() > i; i++) {
            if (ingrediants.get(i).equalsIgnoreCase(ingredientName)) {
                return true;
            }
        }
        return false;
    }

    //This Method counts the num of calories of a recipe based on its ingdrediants
    public double countCalories() {
        calories = 0;
        for (int i = 0; ingrediants.size() > i; i++) { // Java Collection work (3 marks)
            if (ingrediants.get(i) == "Flour") { calories += 364; }
            else if (ingrediants.get(i) == "Sugar") {  calories += 387; }
            else if (ingrediants.get(i) == "Milk") { calories += 42; }
            else if (ingrediants.get(i) == "Butter") { calories += 717; }
            else if (ingrediants.get(i) == "Egg") { calories += 155; }
            else if (ingrediants.get(i) == "Vanilla Extract") { calories += 288 ;}
            else if (ingrediants.get(i) == "Cocoa Powder") { calories += 288;}
            else if (ingrediants.get(i) == "Graham Crackers") { calories += 423 ;}
            else if (ingrediants.get(i) == "Cream Cheese") { calories += 342;}
            else if (ingrediants.get(i) == "Heavy Cream") { calories += 196;}  
            else { calories += 0;}  
        }
        return calories;
    }


    // ToString method that lists every detail of a recipe neatly. (ToString/Equals 6 marks)
    @Override
    public String toString() {
        return "The Recipe Name is: " + getName() + "\nPreptime is: " + getPrepTime() + " minutes \nCooktime is: " + getCookTime() + " minutes \nList of Ingrediants: " + getIngrediants();
    }

    //This method checks if two recipes are the same. (ToString/Equals 6 marks)
    @Override
    public boolean equals(Object other_recipe) {
        if (!(other_recipe instanceof Recipe)) {
            return false;
        }
        if (other_recipe == null || other_recipe.getClass() != getClass()) {
            return false;
        }

        Recipe other_Recipe2 = (Recipe) other_recipe;
        if ((other_Recipe2.getName() != this.getName()) || other_Recipe2.getCookTime() != this.getCookTime() || other_Recipe2.getPrepTime() != this.getPrepTime() || other_Recipe2.getIngrediants() != this.getIngrediants() || other_Recipe2.getTotalTime() != this.getTotalTime()) {
            return false;
        }

        return true;

    } 

     //This method compares two recipes based on the number of calories they have. If calories are tied, it compares the prep+cook time
     // Implements Comparable Interface (4 marks)
     @Override
    public int compareTo(Recipe other_recipe) {
        if (this.countCalories() > other_recipe.countCalories()) {
            return 1;
        }
        else if (this.countCalories() < other_recipe.countCalories()) {
            return -1;
        }
        else {
            if (this.getTotalTime() > other_recipe.getTotalTime()) {
                return 1;
            }
            else if (this.getTotalTime() < other_recipe.getTotalTime()) {
                return -1;
            }
            else {
                return 0;
            }
        }
    }











}