package fr.tours.univ.etu.principalapplication.ViewPrincipal;
import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Dept.Department;

import java.io.IOException;

public class ViewDepartment {
    private final ObservableList<Department> departementList = FXCollections.observableArrayList();
    TextField textid;
    TextField textname;
    TableColumn<Department, Integer> idColumn;
    TableView<Department> affichage;
    TableColumn<Department, String> nameColumn;
    Button btnadd;
    Button btnmod;
    Button btnsupp;
    Button btnaff;
    String id;
    String name;
    VBox vbox;
    HBox hbox;
    Region spacer;

    public void initialize(){
        // Création des zones de texte
        textid = new TextField();
        textid.setPromptText("entrer id ");
        textname = new TextField();
        textname.setPromptText("entrer le nom ");

        // Création de la TableView
        affichage = new TableView<>();
        affichage.setEditable(true);

        // Création des colonnes pour l'affichage
        idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(cellData -> cellData.getValue().deptIdentifierProperty().asObject());

        nameColumn = new TableColumn<>("Nom Departement");
        nameColumn.setCellValueFactory(cellData -> cellData.getValue().deptNameProperty());

        affichage.getColumns().clear();
        // Ajout des colonnes à la TableView
        affichage.getColumns().add(idColumn);
        affichage.getColumns().add(nameColumn);

        // Lier la TableView avec les données (observable list)
        affichage.setItems(departementList);
        idColumn.setPrefWidth(100);
        nameColumn.setPrefWidth(250);

        // Création des boutons
        btnadd = new Button("Add departement");
        btnmod = new Button("Update department");
        btnsupp = new Button("Delete department");
        btnaff = new Button("Show employers department");

        // Action du bouton "Ajouter"
        btnadd.setOnAction(e -> {
            id = textid.getText();
            name = textname.getText();
            if (!id.isEmpty() && !name.isEmpty()) {
                try {
                    int deptId = Integer.parseInt(id);  // Convertir l'ID en entier
                    departementList.add(new Department(name, deptId));  // Ajouter le département
                    textid.clear();
                    textname.clear();
                } catch (NumberFormatException ex) {
                    showError("ID doit être un nombre valide.");
                }
            } else {
                showError("Tous les champs doivent être remplis");
            }
        });

        // Action du bouton "Modifier"
        btnmod.setOnAction(e -> {
            Department selected = affichage.getSelectionModel().getSelectedItem();
            if (selected != null) {
                selected.setName(textname.getText());
                try {
                    selected.setIdentifier(Integer.parseInt(textid.getText()));
                    affichage.refresh();
                    textid.clear();
                    textname.clear();
                } catch (NumberFormatException ex) {
                    showError("ID doit être un nombre valide.");
                }
            } else {
                showError("Veuillez sélectionner un département à modifier");
            }
        });

        // Action du bouton "Supprimer"
        btnsupp.setOnAction(e -> {
            Department selected = affichage.getSelectionModel().getSelectedItem();
            if (selected != null) {
                departementList.remove(selected);
                textid.clear();
                textname.clear();
            } else {
                showError("Veuillez sélectionner un département à supprimer");
            }
        });

        // Action du bouton "Afficher"
        btnaff.setOnAction(e -> {
            affichage.setItems(departementList);
        });

        // Sélectionner un département dans la TableView pour afficher ses données dans les champs de texte
        affichage.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                textid.setText(String.valueOf(newValue.getIdentifier()));
                textname.setText(newValue.getName());
            }
        });

        // Création du layout
        vbox = new VBox(10);
        vbox.getChildren().addAll(
                new Label("Entrez l'id :"),
                textid,
                new Label("Entrez le nom :"),
                textname,
                btnadd,
                btnmod,
                btnsupp,
                btnaff
        );

        hbox = new HBox(10);
        hbox.setStyle("-fx-padding: 10;");
        spacer = new Region();
        HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

        hbox.getChildren().addAll(vbox, spacer, affichage);
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void showDepartmentView(Stage stage ){
        Scene scene = new Scene(hbox, 600, 400);
        stage.setTitle("Departement");
        stage.setScene(scene);
        stage.show();
    }
}
