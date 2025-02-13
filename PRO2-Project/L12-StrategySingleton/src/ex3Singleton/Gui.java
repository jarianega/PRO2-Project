package ex3Singleton;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Gui extends Application {

    @Override
    public void start(Stage stage) {
        assert stage != null;
        stage.setTitle("Exercise 4");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    private final TextField txfName = new TextField();
    private final ListView<Person> lvwNames = new ListView<>();

    private void initContent(GridPane pane) {
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        Label lblName = new Label("Name:");
        Button btnAdd = new Button("Add");

        pane.add(lblName, 0, 0);
        pane.add(txfName, 1, 0);
        pane.add(btnAdd, 2, 0);
        pane.add(lvwNames, 0, 1,3,1);

        lvwNames.setPrefWidth(150);

        btnAdd.setOnAction(event -> addAction());
    }

    private void addAction() {
        String name = txfName.getText();
        Controller.createPerson(name);
        lvwNames.getItems().setAll(Controller.getPersons());
    }
}
