package fr.tours.univ.etu.principalapplication.ViewPrincipal;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.*;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ViewPrincipal extends Application {

    ObservableList<ObservableList<String>> masterData = FXCollections.observableArrayList();
    FilteredList<ObservableList<String>> filteredData;
    TableView<ObservableList<String>> tableView = new TableView<>();

    @Override
    public void start(Stage primaryStage) {

        /** TableView avec 6 colonnes **/
        TableColumn<ObservableList<String>, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get(0)));

        TableColumn<ObservableList<String>, String> surnameCol = new TableColumn<>("Surname");
        surnameCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get(1)));

        TableColumn<ObservableList<String>, String> deptCol = new TableColumn<>("Department");
        deptCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get(2)));

        TableColumn<ObservableList<String>, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get(3)));

        TableColumn<ObservableList<String>, String> arrivalCol = new TableColumn<>("Arrival Time");
        arrivalCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get(4)));

        TableColumn<ObservableList<String>, String> departureCol = new TableColumn<>("Departure Time");
        departureCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get(5)));

        tableView.getColumns().addAll(nameCol, surnameCol, deptCol, statusCol, arrivalCol, departureCol);
        tableView.setPrefWidth(800);

        /** Données **/
        masterData.add(FXCollections.observableArrayList("Ayoub", "El Hatri", "Informatique", "Actif", "08:00", "17:00"));
        masterData.add(FXCollections.observableArrayList("Mohamed", "Ali", "DAE", "Inactif", "09:00", "18:00"));

        filteredData = new FilteredList<>(masterData, p -> true);
        tableView.setItems(filteredData);

        /**     À gauche **/
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(20);
        grid.setVgap(10);
        grid.setAlignment(Pos.TOP_LEFT);

        TextField nameField = new TextField();
        TextField surnameField = new TextField();
        ComboBox<String> deptBox = new ComboBox<>();
        deptBox.getItems().addAll("Informatique", "DMS", "DAE");

        ComboBox<String> statusBox = new ComboBox<>();
        statusBox.getItems().addAll("Actif", "Inactif");

        TextField arrivalField = new TextField();
        arrivalField.setPromptText("Ex: 08:00");

        TextField departureField = new TextField();
        departureField.setPromptText("Ex: 17:00");

        grid.add(new Label("Name:"), 0, 0); grid.add(nameField, 1, 0);
        grid.add(new Label("Surname:"), 0, 1); grid.add(surnameField, 1, 1);
        grid.add(new Label("Department:"), 0, 2); grid.add(deptBox, 1, 2);
        grid.add(new Label("Status:"), 0, 3); grid.add(statusBox, 1, 3);
        grid.add(new Label("Arrival Time:"), 0, 4); grid.add(arrivalField, 1, 4);
        grid.add(new Label("Departure Time:"), 0, 5); grid.add(departureField, 1, 5);

        /** Boutons **/
        Button addButton = new Button("Add Employee");
        Button deleteButton = new Button("Delete Employee");
        Button updateButton = new Button("Update Employee");
        Button afficherButton = new Button("Afficher Pointage");

        grid.add(addButton, 1, 6);
        grid.add(deleteButton, 1, 7);
        grid.add(updateButton, 1, 8);
        grid.add(afficherButton, 1, 9);

        /** Filtre par nom **/
        TextField searchField = new TextField();
        searchField.setPromptText("Search by Name...");
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(emp -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();
                return emp.get(0).toLowerCase().contains(lowerCaseFilter); // emp.get(0) = Name
            });
        });

        /** Actions des boutons **/
        addButton.setOnAction(e -> {
            if (!nameField.getText().isEmpty() && !surnameField.getText().isEmpty()) {
                ObservableList<String> newEmp = FXCollections.observableArrayList(
                        nameField.getText(),
                        surnameField.getText(),
                        deptBox.getValue() != null ? deptBox.getValue() : "",
                        statusBox.getValue() != null ? statusBox.getValue() : "",
                        arrivalField.getText(),
                        departureField.getText()
                );
                masterData.add(newEmp);
                clearFields(nameField, surnameField, deptBox, statusBox, arrivalField, departureField);
            } else {
                showAlert("Erreur", "Le nom et le prénom sont obligatoires !");
            }
        });

        deleteButton.setOnAction(e -> {
            ObservableList<String> selected = tableView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                masterData.remove(selected);
                clearFields(nameField, surnameField, deptBox, statusBox, arrivalField, departureField);
            }
        });

        updateButton.setOnAction(e -> {
            ObservableList<String> selected = tableView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                selected.set(0, nameField.getText());
                selected.set(1, surnameField.getText());
                selected.set(2, deptBox.getValue() != null ? deptBox.getValue() : "");
                selected.set(3, statusBox.getValue() != null ? statusBox.getValue() : "");
                selected.set(4, arrivalField.getText());
                selected.set(5, departureField.getText());
                tableView.refresh();
            }
        });

        afficherButton.setOnAction(e -> showPointageWindow());

        /** Sélection **/
        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, selectedRow) -> {
            if (selectedRow != null) {
                nameField.setText(selectedRow.get(0));
                surnameField.setText(selectedRow.get(1));
                deptBox.setValue(selectedRow.get(2));
                statusBox.setValue(selectedRow.get(3));
                arrivalField.setText(selectedRow.get(4));
                departureField.setText(selectedRow.get(5));
            }
        });

        /** Layout principal **/
        VBox tableWithSearch = new VBox(10, searchField, tableView);
        tableWithSearch.setPadding(new Insets(10));

        BorderPane mainLayout = new BorderPane();
        mainLayout.setPadding(new Insets(10));
        mainLayout.setCenter(tableWithSearch);
        mainLayout.setLeft(grid);

        Scene scene = new Scene(mainLayout, 1100, 600);
        primaryStage.setTitle("Application de Suivi des Employés");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void clearFields(TextField name, TextField surname, ComboBox<?> dept,
                             ComboBox<?> status, TextField arrival, TextField departure) {
        name.clear();
        surname.clear();
        dept.getSelectionModel().clearSelection();
        status.getSelectionModel().clearSelection();
        arrival.clear();
        departure.clear();
    }

    private void showPointageWindow() {
        Stage pointageWindow = new Stage();
        VBox pointageContent = new VBox(10);
        pointageContent.setPadding(new Insets(10));

        pointageContent.getChildren().add(new Label("Liste des Pointages des Employés"));
        pointageContent.getChildren().add(new ListView<>());

        Scene pointageScene = new Scene(pointageContent, 400, 300);
        pointageWindow.setTitle("Pointages des Employés");
        pointageWindow.setScene(pointageScene);
        pointageWindow.show();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
