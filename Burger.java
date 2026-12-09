import java.util.ArrayList;

public class Burger {

    //create class Burger their own variable 
    private String burgerName;                          
    private ArrayList<Ingredient> ingredients;    //arraylist let ingredient and item can + and - , give an null list 

   
    public Burger(String name) {
        this.burgerName = name;
        this.ingredients = new ArrayList<Ingredient>();
    }

    
    public boolean addIngredient(Ingredient ing) { //ing = ingredient 
        if (hasIngredient(ing)) { //set has already ingredient put in an order or not 
            return false;            
        }
        
        ingredients.add(ing); 
        return true;
    }

    
    public boolean removeIngredient(Ingredient ing) {
        if (ing.isRequired()) { //this ingredient are can not be remove ? (bun and patty )
            return false;            
        }
        
        if (!hasIngredient(ing)) {
            return false;            
        }
       
        for (int i = 0; i < ingredients.size(); i++) { //check an ingredient an one by one 
            if (ingredients.get(i).getName().equals(ing.getName())) { //when they check ingredient same wtih user selected 
                ingredients.remove(i); //comfirm ingredient 
                break; //stop cheking 
            }
        }
        return true;
    }

    public boolean hasIngredient(Ingredient ing) {
        for (Ingredient item : ingredients) {
            if (item.getName().equals(ing.getName())) {
                return true;
            }
        }
        return false;
    }

    public double calculatePrice() { //cal the price 
        double total = 0;
        for (Ingredient item : ingredients) {
            total += item.getPrice(); //total plus ingredeint selected 
        }
        
        return total;
    }

    // calculate calories of one burger 
    public int calculateCalories() {
        int total = 0;
        for (Ingredient item : ingredients) {
            total += item.getCalories(); //add the calories of each ingredient 
        }
        
        return total;
    }

    //burger information text 
    public String getBurgerInfo() {
        String info = burgerName + "\n";
        for (Ingredient item : ingredients) {
            info += " - " + item.getName() + "\n";
        }

        info += "Price: RM " + String.format("%.2f", calculatePrice()) + "\n";
        info += "Calories: " + calculateCalories() + " kcal";
        return info;
    }

    public String getName() {
        return burgerName;
    }

    // return a copy of the list, so other classes cannot change the original list
    public ArrayList<Ingredient> getIngredients() {
        return new ArrayList<Ingredient>(ingredients);
    }

     //create a burger 
    public static Burger createBurger(String type) {
        Burger burger; // burger will be retrun 
        Ingredient bun = new Ingredient("Top and Bottom Bun", 1.50, 150, "Bun", true); // the bun is required (true), so it cannot be removed

        if (type.equals("Beef")) {
            burger = new Burger("Beef Burger"); //a new burger 
            burger.addIngredient(bun);//add bun 
            burger.addIngredient(new Ingredient("Beef Patty", 5.00, 250, "Patty", true)); // add the patty
        }
        
         else if (type.equals("Chicken")) {
            burger = new Burger("Chicken Burger");
            burger.addIngredient(bun);
            burger.addIngredient(new Ingredient("Chicken Patty", 4.00, 200, "Patty", true));
         }
        
        else {
            burger = new Burger("Fish Burger");
            burger.addIngredient(bun);
            burger.addIngredient(new Ingredient("Fish Patty", 4.50, 200, "Patty", true));
        }
        
        return burger;   //return the burger object   
    }
}