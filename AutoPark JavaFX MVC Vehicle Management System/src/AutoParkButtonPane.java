import javafx.scene.layout.Pane;
//my imports
import javafx.scene.control.Button;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.application.Application;

public class AutoParkButtonPane extends Pane {
    // Add your code here
    private Button addButton;
    private Button removeButton;
    private Button completeSaleButton;
    private Button resetButton;
    public AutoParkButtonPane() {
        Pane buttonPane = new Pane();

        buttonPane.setStyle("-fx-background-color: white; " + "-fx-border-color: gray; " + "-fx-padding: 10 10;");
        addButton = new Button("Add to Cart");
        addButton.setStyle("-fx-font: 12 arial; -fx-base: rgb(230,230,230); -fx-text-fill: rgb(0,0,0);");
        addButton.relocate(0,0);
        addButton.setPrefSize(125,25);

        removeButton = new Button("Remove Item");
        removeButton.setStyle("-fx-font: 12 arial; -fx-base: rgb(230,230,230); -fx-text-fill: rgb(0,0,0);");
        removeButton.relocate(240,0);
        removeButton.setPrefSize(125,25);

        completeSaleButton = new Button("Complete Sale");
        completeSaleButton.setStyle("-fx-font: 12 arial; -fx-base: rgb(230,230,230); -fx-text-fill: rgb(0,0,0);");
        completeSaleButton.relocate(375,0);
        completeSaleButton.setPrefSize(125,25);

        resetButton = new Button("Reset Stock");
        resetButton.setStyle("-fx-font: 12 arial; -fx-base: rgb(230,230,230); -fx-text-fill: rgb(0,0,0);");
        resetButton.relocate(540,0);
        resetButton.setPrefSize(125,25);

        this.getChildren().addAll(addButton,removeButton,completeSaleButton,resetButton);
    }
    //used for event handlers
    public Button getAddButton(){return addButton;}
    public Button getRemoveButton(){return removeButton;}
    public Button getCompleteSaleButton(){return completeSaleButton;}
    public Button getResetButton(){return resetButton;}
}
