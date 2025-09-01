import java.util.ArrayList;

public class SpecialRecipe extends Recipe { // Extends for Inheritence (5 Marks)
    //Private Instance Variables
    private String cuisine;; // Ex. Italian, Mexican, Filipino, Indian
    private String occasion; // Ex. Birthday, ThanksGiving, Christmas


    //Regular Constructor: (3 marks)
    public SpecialRecipe(String name, ArrayList <String> ingrediants, int prepTime, int cookTime, String cuisine, String occasion) {
        super(name, ingrediants, prepTime, cookTime); // Super inherits from the Parent class (5 Marks)
        this.cuisine = cuisine;
        this.occasion = occasion;
    }
    //Overloading Constructor incase some things are not specified 
    public SpecialRecipe(String name, ArrayList<String> ingredients, String occasion) {
        super(name, ingredients, 0, 0);
        this.occasion = occasion;
        this.cuisine = "Unknown";
    }
    //Overloading Constructor incase some things are not specified 
    public SpecialRecipe() {
        super("Unknown", new ArrayList<>(), 0, 0);
        this.occasion = "None";
        this.cuisine = "Unknown";
    }

    //Getters: (Mutators/Accessors 3 marks)
    public String getCuisine() { return cuisine; }
    public String getOccasion() { return occasion; }

    //Setters: (Mutators/Accessors 3 marks)
    public void setOccasion(String occasion) { this.occasion = occasion; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }


    //Special Methods:

    //Checks if ocassion is not empty, and the recipe is a holiday one
    public boolean isHolidayRecipe() {
        if (occasion != null && !occasion.isEmpty()) {
            return true;
        }
        return false;
    }

    //If a preptime + cooktime is greater than 60 minutes, it is considered time consuming. 
    public boolean isTimeConsuming() {
        return getTotalTime() > 60;
    }

    // A method that compares the calories a specific recipe to a specified double. Returns true or fale;
    public boolean isLowCalorie(double threshold) {
        return countCalories() < threshold;
    }

    //Implements the toString from parent, and adds a section for Cuisine and Occasion
    public String toString() {
        return super.toString() + "\nCuisine: " + cuisine + "\nOccasion: " + occasion;
    }

    //Equals method that checks if two recipes are the same
    @Override
    public boolean equals(Object other) {
        if (!(other instanceof SpecialRecipe)) {
            return false;
        }
        if (other == null || other.getClass() != getClass()) {
            return false;
        }

        SpecialRecipe other2 = (SpecialRecipe) other;
        if ((other2.isTimeConsuming() != this.isTimeConsuming()) || other2.isHolidayRecipe() != this.isHolidayRecipe()) {
            return false;
        }

        return true;
    }
    
}

