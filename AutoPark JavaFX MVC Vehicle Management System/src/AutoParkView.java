import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.Pane;
import javafx.collections.ObservableList;
import javafx.collections.FXCollections;
import javafx.scene.control.TextField;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AutoParkView extends Pane {
    AutoPark model;
    //listviews
    private ListView<String> inventoryList;
    private ListView<String> cartList;
    private ListView<String> popularItemsList;
    //buttons
    private Button addButton;
    private Button removeButton;
    private Button completeSaleButton;
    private Button resetButton;
    //label
    private Label cartLabel;
    //text fields
    private TextField numSalesField;
    private TextField revenueField;
    private TextField moneyPerSaleField;
    //miscellaneous/other
    private Map<Item, Integer> currentCart = new HashMap<>();
    private double cartTotal = 0.0;
    //getters for listviews
    public ListView<String> getInventoryList() {
        return inventoryList;
    }
    public ListView<String> getCartList() {
        return cartList;
    }
    public ListView<String> getPopularItemsList() {
        return popularItemsList;
    }
    //getters for buttons
    public Button getAddButton(){return addButton;}
    public Button getRemoveButton(){return removeButton;}
    public Button getCompleteSaleButton(){return completeSaleButton;}
    public Button getResetButton(){return resetButton;}
    //getter for label
    public Label getCartLabel(){return cartLabel;}
    //getter for textfields
    public TextField getNumSalesField() {return numSalesField;}
    public TextField getRevenueField() {return revenueField;}
    public TextField getMoneyPerSaleField() {return moneyPerSaleField;}

    public AutoParkView(AutoPark m) {
        model = m;
        //LABELS
        Label l1 = new Label("Park Inventory:");
        l1.relocate(30, 10);
        cartLabel = new Label("Current Cart ($0.0):");//originally known as l2 (for refernce)
        cartLabel.relocate(320, 10);
        Label l3 = new Label("Park Summary:");
        l3.relocate(605, 10);
        Label l4 = new Label("# Sales:");
        l4.relocate(615, 40);
        Label l5 = new Label("Revenue:");
        l5.relocate(615, 70);
        Label l6 = new Label("$ / Sale:");
        l6.relocate(615, 100);
        Label l7 = new Label("Most Popular Items:");
        l7.relocate(605, 130);
        //LISTVIEWS
        inventoryList = new ListView<>();
        inventoryList.relocate(30, 40);
        inventoryList.setPrefSize(280, 260);

        cartList = new ListView<>();
        cartList.relocate(320, 40);
        cartList.setPrefSize(280, 260);

        popularItemsList = new ListView<>();
        popularItemsList.relocate(605, 150);
        popularItemsList.setPrefSize(170, 150);

        numSalesField = new TextField("0");
        numSalesField.relocate(680, 40);
        numSalesField.setPrefSize(95, 20);
        //numSalesField.setEditable(false);

        revenueField = new TextField("0.00");
        revenueField.relocate(680, 70);
        revenueField.setPrefSize(95, 20);
        //revenueField.setEditable(false);

        moneyPerSaleField = new TextField("N/A");
        moneyPerSaleField.relocate(680, 100);
        moneyPerSaleField.setPrefSize(95, 20);
        //moneyPerSaleField.setEditable(false);
        //add the item ADDED to the CART LIST
        addButton = new Button("Add to Cart");
        addButton.setStyle("-fx-font: 12 arial; -fx-base: rgb(230,230,230); -fx-text-fill: rgb(0,0,0);");
        addButton.relocate(100, 310);
        addButton.setPrefSize(125, 25);
        addButton.setDisable(true);
        //remove the item selected
        removeButton = new Button("Remove Item");
        removeButton.setStyle("-fx-font: 12 arial; -fx-base: rgb(230,230,230); -fx-text-fill: rgb(0,0,0);");
        removeButton.relocate(330, 310);
        removeButton.setPrefSize(125, 25);
        removeButton.setDisable(true);
        //button to complete the sale
        completeSaleButton = new Button("Complete Sale");
        completeSaleButton.setStyle("-fx-font: 12 arial; -fx-base: rgb(230,230,230); -fx-text-fill: rgb(0,0,0);");
        completeSaleButton.relocate(465, 310);
        completeSaleButton.setPrefSize(125, 25);
        completeSaleButton.setDisable(true);
        //button to reset stock
        resetButton = new Button("Reset Stock");
        resetButton.setStyle("-fx-font: 12 arial; -fx-base: rgb(230,230,230); -fx-text-fill: rgb(0,0,0);");
        resetButton.relocate(635, 310);
        resetButton.setPrefSize(125, 25);

        getChildren().addAll(l1,cartLabel,l3,l4,l5,l6,l7,inventoryList,cartList,popularItemsList,numSalesField,revenueField,moneyPerSaleField,addButton,removeButton,completeSaleButton,resetButton);
        //set pref size to desired dimensions
        setPrefSize(800, 350);
    }
}