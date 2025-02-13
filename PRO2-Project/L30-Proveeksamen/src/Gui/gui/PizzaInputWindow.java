package Gui.gui;

import Gui.controller.Controller;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class PizzaInputWindow extends Stage {
    public PizzaInputWindow(String title, Stage owner) {
        this.initOwner(owner);
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setMinHeight(100);
        this.setMinWidth(200);
        this.setResizable(false);

        this.setTitle(title);
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        this.setScene(scene);
    }

    // -------------------------------------------------------------------------

    private TextField txfName = new TextField();
    private TextField txfPrice = new TextField();

    private void initContent(GridPane pane) {
        pane.setPadding(new Insets(20));
        pane.setHgap(20);
        pane.setVgap(10);

        Label lblName = new Label("Navn:");
        pane.add(lblName, 0, 0);
        pane.add(txfName, 1, 0);

        Label lblPrice = new Label("Pris:");
        pane.add(lblPrice, 0, 1);
        pane.add(txfPrice, 1, 1);

        Button btnCreate = new Button("Lav pizza");
        pane.add(btnCreate, 0, 3);
        btnCreate.setOnAction(event -> createAction());
    }

    private void createAction() {
        String name = txfName.getText();
        String priceFromTxf = txfPrice.getText();
        double price;

        if (name.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Navnet skal udfyldes");
            alert.showAndWait();
            return;
        }

        try {
            price = Double.parseDouble(priceFromTxf);
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Prisen skal være et tal");
            alert.showAndWait();
            return;
        }

        Controller.createPizza(name, price);
        // clear felterne
        this.close();
    }
}
