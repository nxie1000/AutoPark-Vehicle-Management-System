import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.Label;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
// FOR THE APPLICATION
public class AutoParkApp extends Application {
    AutoPark model;
    AutoParkView view;
    private Map<Item,Integer> currentCart = new HashMap<>();//use HashMap to
    private double cartTotal = 0.0;//total cost in cart

    public AutoParkApp() {
        model = AutoPark.createPark();
        view = new AutoParkView(model);
    }
    public void start(Stage primaryStage){
        view.getInventoryList().setOnMousePressed(new EventHandler<MouseEvent>(){
            @Override //disable/enable the add button based on whether or not some item is selected
            public void handle(MouseEvent mouseEvent){
                int x = view.getInventoryList().getSelectionModel().getSelectedIndex();
                view.getAddButton().setDisable(x==-1);
            }
        });
        view.getAddButton().setOnAction(new EventHandler<ActionEvent>(){
            @Override//calling addToCart once add button is selected for a given item
            public void handle(ActionEvent actionEvent){
                int x = view.getInventoryList().getSelectionModel().getSelectedIndex();
                if (x!=-1){//ensuring an item is selected
                    Item xItem = model.getItemsInStock().get(x);
                    addToCart(xItem);
                    updateView();
                }
                view.getAddButton().setDisable(true);//ADDED LATER TO SOLVE THE ISSUE WITH BUTTON ENABLING
            }
        });
        view.getCartList().setOnMousePressed(new EventHandler<MouseEvent>(){
            @Override//disabling/enabling remove button depending on whether or not something is selected from cartList
            public void handle(MouseEvent mouseEvent){
                int x = view.getCartList().getSelectionModel().getSelectedIndex();
                view.getRemoveButton().setDisable(x == -1);
            }
        });
        view.getRemoveButton().setOnAction(new EventHandler<ActionEvent>(){
            @Override//call removeItemFromCart(x) for the remove button
            public void handle(ActionEvent actionEvent){
                int x = view.getCartList().getSelectionModel().getSelectedIndex();
                if (x!=-1){
                    removeItemFromCart(x);
                    updateView();
                }
            }
        });
        view.getCompleteSaleButton().setOnAction(new EventHandler<ActionEvent>(){
            @Override//complete sale,only when the cart isn't empty; call the completeSale() method
            public void handle(ActionEvent actionEvent){
                if (!currentCart.isEmpty()){
                    completeSale();
                    updateView();
                }
            }
        });
        view.getResetButton().setOnAction(new EventHandler<ActionEvent>(){
            @Override//resetStock() called,we would like to reset the model to previous state.
            public void handle(ActionEvent actionEvent){
                resetStock();
                updateView();
            }
        });
        primaryStage.setTitle("VroomVille Vehicle Haven - Sales and Inventory");//name
        primaryStage.setScene(new Scene(view));
        primaryStage.setResizable(false);//preventing resizing from user
        primaryStage.show();
        updateView();
    }
    private void addToCart(Item item){
        if (item.getInvQuantity()>0){
            currentCart.put(item,currentCart.getOrDefault(item,0)+1);
            item.sellUnits(1);//call sellUnits from Item class and sell 1 for each time the button is clicked
            cartTotal+=item.getPrice();//add to total cost
        }
    }
    private void removeItemFromCart(int x){
        ObservableList<String> cartItems = view.getCartList().getItems();
        String selected = cartItems.get(x);
        String[] parts = selected.split(" x ");//we have to use .split() function to break up into parts
        if (parts.length>1){
            String itemDetails = parts[1].split(":")[0].trim();//[0] is for the quantity, [1] index is for the item's information; helps us break it down easier
            Item itemToRemove = null;
            for (Item item:currentCart.keySet()){//check for the item in set of keys in hashmap
                if (item.toString().startsWith(itemDetails)){
                    itemToRemove = item;
                    break;//exit loop
                }
            }
            if (itemToRemove!=null){//if an itemToRemove is in the cart
                int currentQuantity = currentCart.get(itemToRemove);
                if (currentQuantity>1){
                    currentCart.put(itemToRemove,currentQuantity-1);
                } else{
                    currentCart.remove(itemToRemove);//remove entirely if it's 1
                }
                itemToRemove.sellUnits(1);
                cartTotal-=itemToRemove.getPrice();//after removing, the cartTotal decreases (naturally)
            }
        }
    }
    private void completeSale(){
        int numberOfItemsSold = 0;//reset # of items sold
        double saleRevenue = 0.0;//reset revenue
        for (Map.Entry<Item,Integer> entry:currentCart.entrySet()){
            numberOfItemsSold+=entry.getValue();//increment #of items sold accordingly
            saleRevenue+=entry.getKey().getPrice()*entry.getValue();//update and increment total revenue
            model.recordSale(entry.getKey(),entry.getValue());
        }
        model.incrementSales();//sales + 1
        model.increaseRevenue(saleRevenue);
        currentCart.clear();//erase stuff in currentCart, no longer needed as we completed sale
        cartTotal = 0.0;//no longer needed since cart will be cleared.
    }
    private void resetStock(){
        model = AutoPark.createPark();
        currentCart.clear();//revert to original state
        cartTotal = 0.0;//clear amount
    }
    private void updateView(){
        List<String> inventoryDisplayList = new ArrayList<>();//what goes onto the inventory list on window application
        for (Item item:model.getItemsInStock()) {
            if (item.getInvQuantity()>0){//if at least one of an item has been selected/bought, display it in the cart
                inventoryDisplayList.add(item.toString());
            }
        }
        view.getInventoryList().setItems(FXCollections.observableArrayList(inventoryDisplayList));
        view.getInventoryList().refresh();
        List<String> cartDisplayList = new ArrayList<>();//update cart
        for (Map.Entry<Item,Integer> entry:currentCart.entrySet()){
            cartDisplayList.add(entry.getValue() +" x " +entry.getKey().toString() +", price $" +String.format("%.2f",entry.getKey().getPrice()) +" each");
        }//doing the string formatting for 1 x [Item name] etc
        view.getCartList().setItems(FXCollections.observableArrayList(cartDisplayList));
        view.getCartLabel().setText("Current Cart ($" +String.format("%.2f", cartTotal) +"):");//2 decimal places for money
        view.getCompleteSaleButton().setDisable(currentCart.isEmpty());//disable completeSale if there's nothing in the cart
        view.getNumSalesField().setText(String.valueOf(model.getNumSales()));
        view.getRevenueField().setText(String.format("%.2f",model.getRevenue()));//return the revenue to 2 decimal places for money format

        if (model.getNumSales()>0){//only when at least 1 sale is made
            view.getMoneyPerSaleField().setText(String.format("%.2f",model.getRevenue()/model.getNumSales()));
            //for the $/sale average, dividing total revenue by # of sales
        } else{
            view.getMoneyPerSaleField().setText("N/A");//when no sales, don't do anything
        }
        String[] popularItems = model.getTop3PopularItems();
        view.getPopularItemsList().setItems(FXCollections.observableArrayList(popularItems));//update this with top 3
        //view.getRemoveButton().setDisable(view.getCartList().getSelectionModel().getSelectedIndex() == -1);
        //view.getAddButton().setDisable(view.getInventoryList().getSelectionModel().getSelectedIndex()<0);//TO ENSURE ADD BUTTON IS USUALLY DISABLED IF NOTHING IS SELECTED
        view.getAddButton().setDisable(true);//TO ENSURE ADD BUTTON IS USUALLY DISABLED IF NOTHING IS SELECTED
        view.getRemoveButton().setDisable(true);//disabling/enabling add and remove button
    }
    public static void main(String[] args){ launch(args); }
}