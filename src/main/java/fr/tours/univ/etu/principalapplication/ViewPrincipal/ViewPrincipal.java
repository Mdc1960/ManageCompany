package fr.tours.univ.etu.principalapplication.ViewPrincipal;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.*;

public class ViewPrincipal extends Application {

    @Override
    public void start(Stage primaryStage) {
        VBox mainLayout = new VBox(10);
        mainLayout.setPadding(new Insets(10));

        /**Création des sections**/
        mainLayout.getChildren().addAll(
                createNameSection(),
                createSurnameSection(),
                createDepartmentNameSection(),
                createStatusSection(),
                createArrivalTimeSection(),
                createDepartureTimeSection(),
                createAddEmployeeButton(),
                createDeleteEmployeeButton(),
                createUpdateEmployeeButton(),
                createAfficherPointageButton()
        );

        /**Création de la scène**/
        Scene scene = new Scene(mainLayout, 800, 600);
        primaryStage.setTitle("Application de Suivi des Employés");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**Créer une section avec un label et un champ de texte**/
    private HBox createSection(String labelText, javafx.scene.Node inputField) {
        HBox section = new HBox(10);
        section.setAlignment(Pos.CENTER_LEFT);
        Label label = new Label(labelText + ":");
        section.getChildren().addAll(label, inputField);
        return section;
    }

    /**Section pour le nom de l'employé**/
    private VBox createNameSection() {
        return new VBox(10, createSection("Name", new TextField()));
    }

    /**Section pour le prénom de l'employé**/
    private VBox createSurnameSection() {
        return new VBox(10, createSection("Surname", new TextField()));
    }

    /**Section pour le nom du département (avec un ComboBox)**/
    private VBox createDepartmentNameSection() {
        ComboBox<String> departmentComboBox = new ComboBox<>();
        departmentComboBox.getItems().addAll("Informatique", "DMS", "DAE");
        return new VBox(10, createSection("Department Name", departmentComboBox));
    }

    /**Section pour le statut de l'employé (avec un ComboBox)**/
    private VBox createStatusSection() {
        ComboBox<String> statusComboBox = new ComboBox<>();
        statusComboBox.getItems().addAll("Actif", "Inactif");
        return new VBox(10, createSection("Status", statusComboBox));
    }

    /**Section pour l'heure d'arrivée de l'employé**/
    private VBox createArrivalTimeSection() {
        TextField arrivalTimeField = new TextField();
        arrivalTimeField.setPromptText("Ex: 08:00");
        return new VBox(10, createSection("Arrival Time", arrivalTimeField));
    }

    /**Section pour l'heure de départ de l'employé**/
    private VBox createDepartureTimeSection() {
        TextField departureTimeField = new TextField();
        departureTimeField.setPromptText("Ex: 17:00");
        return new VBox(10, createSection("Departure Time", departureTimeField));
    }

    /**Bouton pour ajouter un employé**/
    private VBox createAddEmployeeButton() {
        Button addButton = new Button("Add Employee");
        addButton.setOnAction(e -> addEmployee());
        VBox vbox = new VBox(10, addButton);
        return vbox;
    }

    /**Bouton pour supprimer un employé**/
    private VBox createDeleteEmployeeButton() {
        Button deleteButton = new Button("Delete Employee");
        deleteButton.setOnAction(e -> deleteEmployee());
        VBox vbox = new VBox(10, deleteButton);
        return vbox;
    }

    /**Bouton pour mettre à jour un employé**/
    private VBox createUpdateEmployeeButton() {
        Button updateButton = new Button("Update Employee");
        updateButton.setOnAction(e -> updateEmployee());
        VBox vbox = new VBox(10, updateButton);
        return vbox;
    }

    /**Bouton pour afficher le pointage**/
    private VBox createAfficherPointageButton() {
        Button afficherButton = new Button("Afficher Pointage");
        afficherButton.setOnAction(e -> showPointageWindow());
        VBox vbox = new VBox(10, afficherButton);
        return vbox;
    }

    /**Méthode qui simule l'ajout d'un employé**/
    private void addEmployee() {
        /**Ajouter l'employé ici en récupérant les informations des champs (ex: nom, prénom, département, etc.)**/
        System.out.println("Ajout de l'employé...");
    }

    /**Méthode qui simule la suppression d'un employé**/
    private void deleteEmployee() {
        /**Supprimer l'employé ici en utilisant les informations des champs**/
        System.out.println("Suppression de l'employé...");
    }

    /**Méthode qui simule la mise à jour des informations d'un employé**/
    private void updateEmployee() {
        /**Mettre à jour l'employé ici en utilisant les informations des champs**/
        System.out.println("Mise à jour de l'employé...");
    }

    /**Afficher la fenêtre des pointages**/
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

    public static void main(String[] args) {
        launch(args);
    }
}

