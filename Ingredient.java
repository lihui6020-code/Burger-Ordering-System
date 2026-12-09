public class Ingredient {
	
	//data system need ,use private , not easy to change information 
	private String name; 
	private double price;
	private int calories;
	private String category;
	private boolean required;
	
	// create constructor ,give to data place can store 
	public Ingredient (String name, double price, int calories, String category, boolean required){
		
		//My own = transmitted in
		this.name = name;
		this.price = price;
		this.calories = calories;
		this.category = category;
		this.required = required;
		
	}
	
	//A lock opens a private door, use a method opens it.
	public String getName(){
		return name; //for later coding purposes, some code may need to be called back 
	}
	
	public double getPrice(){
		return price;
	}
	
	public int getCalories(){
		return calories;
	}
	
	public String getCategory(){
		return category;
	}
	
	public boolean isRequired(){ //burger - bun stay or dont stay 
		return required;
	}
	
	//Override the original Java version's format.
	@Override
	public String toString(){ //all data change to dataType 
		return name + " (RM " + price + ", " + calories + " kcal)"; 
	}
}