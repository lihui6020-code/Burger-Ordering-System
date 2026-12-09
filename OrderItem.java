public class OrderItem { //add cart function 

    private Burger orderBurger;    // the burger that the customer ordered 
    private int quantity; //how many of this burger 

    //burger object pass into this part
    public OrderItem(Burger burger, int quantity) {  
        this.orderBurger = burger; //save burger 
        this.quantity = quantity; //save quantiti 
    }

    //return the burger object of this order item 
    public Burger getBurger() {
        return orderBurger;
    }

    //return quantiti 
    public int getQuantity() {
        return quantity;
    }

    //amount = one burger price x quantiti 
    public double getAmount() {
        return orderBurger.calculatePrice() * quantity;
    }

    //total = one burger x quantiti 
    public int getTotalCalories() {
        return orderBurger.calculateCalories() * quantity;
    }

    @Override //replace the default toString of java 
    public String toString() {
        return orderBurger.getName() + "  x" + quantity + "  |  " + getTotalCalories() + " kcal"  + "  |  RM " + String.format("%.2f", getAmount());
               
    }
}