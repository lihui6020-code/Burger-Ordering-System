import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import java.util.ArrayList;

public class Main extends Application {

    // images setting ,put in syste, 
    private String imageFolder = "file:images/";
    private String imageExt = ".png";

    
    private Burger mainBurger;                    
    private Ingredient selectedIngredient;    
    private int quantity = 1;
    private ArrayList<Ingredient> menu = new ArrayList<>();     
    private ArrayList<Button> addButtons = new ArrayList<>();   
    private ArrayList<OrderItem> cart = new ArrayList<>();      

    private VBox middleBox = new VBox(0);       
    private HBox removeBox = new HBox(10);      
    private Label removeLabel = new Label("");
    private Label nameLabel = new Label("Please select a burger");
    private Label summaryLabel = new Label("");
    private Label qtyLabel = new Label("1");
    private Label feedbackLabel = new Label("");
    private Button minusBtn = new Button("-");
    private Button plusBtn = new Button("+");
    private Button addCartBtn = new Button("Add cart");
    private Button clearBtn = new Button("Clear");
    private GridPane cartGrid = new GridPane();   

    @Override
    public void start(Stage stage) {

        // letf side button for choose ingredient 
        menu.add(new Ingredient("Cheese", 1.50, 70, "Cheese", false));
        menu.add(new Ingredient("Lettuce", 0.50, 5, "Vegetable", false));
        menu.add(new Ingredient("Tomato", 0.50, 10, "Vegetable", false));
        menu.add(new Ingredient("Ketchup", 0.30, 20, "Sauce", false));
        menu.add(new Ingredient("Egg", 1.50, 90, "Extra", false));

        // Top side : Title and choose type of patty 
        Label title = new Label("Burger Order U Can Choose ~");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        Button beefBtn = new Button("Beef");
        Button chickenBtn = new Button("Chicken");
        Button fishBtn = new Button("Fish");
        beefBtn.setOnAction(e -> selectBurger("Beef"));
        chickenBtn.setOnAction(e -> selectBurger("Chicken"));
        fishBtn.setOnAction(e -> selectBurger("Fish"));

        HBox topBox = new HBox(20);
        topBox.setPadding(new Insets(30));
        topBox.getChildren().addAll(title, beefBtn, chickenBtn, fishBtn);

        // Letf side , ingredient and price for each ingredient
        VBox leftBox = new VBox(40);
        leftBox.setPadding(new Insets(50));
        leftBox.getChildren().add(new Label("Add ingredients ~ :"));
        for (Ingredient ing : menu) {
            Button b = new Button(ing.getName() + "   RM " + String.format("%.2f", ing.getPrice()));
            b.setPrefWidth(190);
            b.setOnAction(e -> addToBurger(ing));
            addButtons.add(b);
            leftBox.getChildren().add(b);
        }

        // middle foto + Remove ingredient + quatiti 
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        Button removeBtn = new Button("Remove");
        Button cancelBtn = new Button("Cancel");
        removeBtn.setOnAction(e -> removeSelected());
        cancelBtn.setOnAction(e -> cancelRemove());
        removeBox.getChildren().addAll(removeLabel, removeBtn, cancelBtn);
        removeBox.setVisible(false);          

        minusBtn.setOnAction(e -> changeQuantity(-1)); //press -1 button , quatiti will -1
        plusBtn.setOnAction(e -> changeQuantity(1));//press 1 button, quatiti will become +1
        addCartBtn.setOnAction(e -> addToCart());
        clearBtn.setOnAction(e -> clearOrder());
        HBox qtyBox = new HBox(10);
        qtyBox.getChildren().addAll(minusBtn, qtyLabel, plusBtn, addCartBtn, clearBtn);

        VBox centerBox = new VBox(20);
        centerBox.setPadding(new Insets(10));
        centerBox.getChildren().addAll(nameLabel, middleBox, removeBox, qtyBox, summaryLabel);

        // Right side, add cart 
        Label cartTitle = new Label("Item Cart");
        cartTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        cartGrid.setHgap(20);
        cartGrid.setVgap(8);
        Button clearCartBtn = new Button("Clear cart");
        clearCartBtn.setOnAction(e -> clearCart());

        VBox rightBox = new VBox(10);
        rightBox.setPadding(new Insets(10));
        rightBox.setPrefWidth(380);
        rightBox.getChildren().addAll(cartTitle, cartGrid, clearCartBtn);

        // bottom : the feedback msg 
        feedbackLabel.setPadding(new Insets(30));

        // all in the border pane 
        BorderPane root = new BorderPane();
        root.setTop(topBox);
        root.setLeft(leftBox);
        root.setCenter(centerBox);
        root.setRight(rightBox);
        root.setBottom(feedbackLabel);

        stage.setTitle("Burger Order Station");
        stage.setScene(new Scene(root, 1100, 720));
        stage.show();
    }

    // choose type of burger 
    private void selectBurger(String type) {
        mainBurger = Burger.createBurger(type);     // handle data pass by Burger
        quantity = 1;
        selectedIngredient = null;
        removeBox.setVisible(false);
  
        showMessage(mainBurger.getName() + " selected.", false);
        refresh();
    }

    // add ingredient 
    private void addToBurger(Ingredient ing) {
        boolean ok = mainBurger.addIngredient(ing);      // pass object to burger 
        if (ok) {
            showMessage(ing.getName() + " added.", false); //check ingredient ready have or no 
        } else {
            showMessage(ing.getName() + " is already in the burger.", true);
        }
        refresh();
    }

    // middle ingredient foto, can remove or not  
    private void pickIngredient(Ingredient ing) {
        if (ing.isRequired()) {
            removeBox.setVisible(false);
            showMessage(ing.getName() + " cannot be removed.", true); // bun and patty can not be remove 
        } else {
            selectedIngredient = ing;
            removeLabel.setText("Remove " + ing.getName() + "?"); //ask again sure tp remove 
            removeBox.setVisible(true);
        }
    }

    // function button remove 
    private void removeSelected() {
        mainBurger.removeIngredient(selectedIngredient); //Remove the selected ingredients from the current burger.
        showMessage(selectedIngredient.getName() + " removed.", false); //show the msg 
        selectedIngredient = null; //this ingredient now not in the burger 
        removeBox.setVisible(false); //hide
        refresh(); //refresh the middle foto when do adjuct 
    }

    // function cancel 
    private void cancelRemove() {
        selectedIngredient = null;
        removeBox.setVisible(false);
        showMessage("Remove cancelled.", false);
    }

    // item quatiti max 5, min 1
    private void changeQuantity(int change) {
        int newQty = quantity + change;
        if (newQty < 1) {
            showMessage("Quantity cannot be less than 1.", true);
        } else if (newQty > 5) {
            showMessage("Quantity cannot be more than 5.", true);
        } else {
            quantity = newQty;
            showMessage("", false);
        }
        refresh(); 
    }

    // burger item add to cart and claer middle 
    private void addToCart() {
        OrderItem item = new OrderItem(mainBurger, quantity);   // pass Burger to OrderItem
        cart.add(item);
        showMessage(mainBurger.getName() + " x" + quantity + " added to cart.", false);
        resetOrder();
        refreshCart();
    }

    // clear the order .middle one 
    private void clearOrder() {
        resetOrder();
        showMessage("Order cleared.", false);
    }

    // claer the cart item , right side
    private void clearCart() {
        cart.clear();
        showMessage("Cart cleared.", false);
        refreshCart();
    }

    // reset , burger become a new order, but not avoid OrderItem(cart)
    private void resetOrder() {
        mainBurger = null;
        selectedIngredient = null;
        quantity = 1;
        removeBox.setVisible(false);
        refresh();
    }

 
    // 
    private void showMessage(String text, boolean isError) {
        feedbackLabel.setText(text);
        if (isError) { 
            feedbackLabel.setTextFill(Color.RED); //when wrong show red 
        }
         else {
            feedbackLabel.setTextFill(Color.GREEN); //when succesful Green 
        }
    }

    // name of ingredient , png format 
    private String getImageName(Ingredient ing) {
        String n = ing.getName();
        String file = "";
        if (n.equals("Beef Patty")) {
            file = "patty.beep";
        } else if (n.equals("Chicken Patty")) {
            file = "patty.chicken";
        } else if (n.equals("Fish Patty")) {
            file = "patty.fish";
        } else if (n.equals("Cheese")) {
            file = "cheese";
        } else if (n.equals("Lettuce")) {
            file = "veg.lettuce";
        } else if (n.equals("Tomato")) {
            file = "veg.tomato";
        } else if (n.equals("Ketchup")) {
            file = "saurce.ketchup";
        } else if (n.equals("Egg")) {
            file = "extra.egg";
        }
        return file;
    }

    // make foto 
    private ImageView makeImage(String fileName) {
        Image img = new Image(imageFolder + fileName + imageExt);
        ImageView iv = new ImageView(img);
        iv.setFitWidth(90);
        iv.setPreserveRatio(true);
        return iv;
    }

    // foto can press and beside have name of ingredient and calories 
    private void addRow(Ingredient ing, String imageName, String text) {
        Button box = new Button();
        box.setGraphic(makeImage(imageName));
        box.setOnAction(e -> pickIngredient(ing));
        Label kcalLabel = new Label(text);

        HBox row = new HBox(20);
        row.setAlignment(Pos.CENTER_LEFT);
        row.getChildren().addAll(box, kcalLabel);
        middleBox.getChildren().add(row);
    }

    // refresh middle show 
    private void refresh() {
        middleBox.getChildren().clear();
        qtyLabel.setText(String.valueOf(quantity));

        if (mainBurger == null) {
            nameLabel.setText("Please choose a burger");
            summaryLabel.setText("");
            return;
        }

        nameLabel.setText(mainBurger.getName());

        // find out bun fisrt , categories is Bun 
        Ingredient bun = null;
        for (Ingredient ing : mainBurger.getIngredients()) {
            if (ing.getCategory().equals("Bun")) {
                bun = ing;
            }
        }

        // Top Bun > other ingredient > Bottom Bun
        if (bun != null) {
            addRow(bun, "top.bun", bun.getName() + "   " + bun.getCalories() + " kcal");
        }
        for (Ingredient ing : mainBurger.getIngredients()) {
            if (!ing.getCategory().equals("Bun")) {
                addRow(ing, getImageName(ing), ing.getName() + "   " + ing.getCalories() + " kcal");
            }
        }
        if (bun != null) {
            addRow(bun, "bottom.bun", "");
        }

        double totalPrice = mainBurger.calculatePrice() * quantity;
        int totalCalories = mainBurger.calculateCalories() * quantity;
        summaryLabel.setText("Price per burger: RM " + String.format("%.2f", mainBurger.calculatePrice())
                + "\nQuantity: " + quantity
                + "\nTotal price: RM " + String.format("%.2f", totalPrice)
                + "\nTotal calories: " + totalCalories + " kcal");
    }

    // text size of cart part 
    private Label makeHeader(String text) {
        Label l = new Label(text);
        l.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        return l;
    }

    //place of cart setting 
    private void refreshCart() {
        cartGrid.getChildren().clear();
        cartGrid.add(makeHeader("Item"), 0, 0);
        cartGrid.add(makeHeader("Qty"), 1, 0);
        cartGrid.add(makeHeader("Total kcal"), 2, 0);
        cartGrid.add(makeHeader("Amount (RM)"), 3, 0);

        int row = 1;
        int totalQty = 0;
        int totalCal = 0;
        double totalAmount = 0;

        for (OrderItem item : cart) {
            cartGrid.add(new Label(item.getBurger().getName()), 0, row);
            cartGrid.add(new Label(String.valueOf(item.getQuantity())), 1, row);
            cartGrid.add(new Label(String.valueOf(item.getTotalCalories())), 2, row);
            cartGrid.add(new Label(String.format("%.2f", item.getAmount())), 3, row);

            totalQty += item.getQuantity();
            totalCal += item.getTotalCalories();
            totalAmount += item.getAmount();
            row++;
        }

        //total 
        cartGrid.add(makeHeader("Total"), 0, row);
        cartGrid.add(makeHeader(String.valueOf(totalQty)), 1, row);
        cartGrid.add(makeHeader(String.valueOf(totalCal)), 2, row);
        cartGrid.add(makeHeader(String.format("%.2f", totalAmount)), 3, row);
    }

    public static void main(String[] args) {
        launch(args);
    }
}