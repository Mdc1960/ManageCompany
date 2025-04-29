package fr.tours.univ.etu.principalapplication.ViewPrincipal;

import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Dept.Department;

public class ViewDepartment {
    private final ObservableList<Department> departementList = FXCollections.observableArrayList();
    private final FilteredList<Department> filteredList = new FilteredList<>(departementList, p -> true);

    TextField textid;
    TextField textname;
    TextField filterField;

    TableView<Department> affichage;
    TableColumn<Department, Integer> idColumn;
    TableColumn<Department, String> nameColumn;

    Button btnadd;
    Button btnmod;
    Button btnsupp;
    Button btnaff;

    VBox vbox;
    VBox mainVBox;
    HBox hbox;
    Region spacer;

    public void initialize() {
        // Zones de texte
        textid = new TextField();
        textid.setPromptText("Entrer ID");
        textname = new TextField();
        textname.setPromptText("Entrer le nom");

        // Filtre
        filterField = new TextField();
        filterField.setPromptText("Filtrer par ID ou nom...");
        filterField.textProperty().addListener((obs, oldVal, newVal) -> {
            filteredList.setPredicate(dept -> {
                if (newVal == null || newVal.isEmpty()) return true;
                String lower = newVal.toLowerCase();
                return String.valueOf(dept.getIdentifier()).contains(lower) ||
                        dept.getName().toLowerCase().contains(lower);
            });
        });

        // TableView
        affichage = new TableView<>();
        affichage.setEditable(true);

        idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(cellData -> cellData.getValue().deptIdentifierProperty().asObject());

        nameColumn = new TableColumn<>("Nom Département");
        nameColumn.setCellValueFactory(cellData -> cellData.getValue().deptNameProperty());

        affichage.getColumns().addAll(idColumn, nameColumn);
        affichage.setItems(filteredList);
        idColumn.setPrefWidth(100);
        nameColumn.setPrefWidth(250);

        // Boutons
        btnadd = new Button("Ajouter Département");
        btnmod = new Button("Modifier Département");
        btnsupp = new Button("Supprimer Département");
        btnaff = new Button("Afficher Liste");

        // Action Ajouter
        btnadd.setOnAction(e -> {
            String idText = textid.getText();
            String name = textname.getText();

            if (!idText.isEmpty() && !name.isEmpty()) {
                try {
                    int deptId = Integer.parseInt(idText);
                    boolean idExists = departementList.stream()
                            .anyMatch(dept -> dept.getIdentifier() == deptId);
                    if (idExists) {
                        showError("Un département avec cet ID existe déjà.");
                        return;
                    }

                    departementList.add(new Department(name, deptId));
                    textid.clear();
                    textname.clear();
                } catch (NumberFormatException ex) {
                    showError("ID doit être un nombre valide.");
                }
            } else {
                showError("Tous les champs doivent être remplis.");
            }
        });

        // Action Modifier
        btnmod.setOnAction(e -> {
            Department selected = affichage.getSelectionModel().getSelectedItem();
            if (selected != null) {
                String newName = textname.getText();
                String newIdText = textid.getText();
                try {
                    int newId = Integer.parseInt(newIdText);
                    boolean idExists = departementList.stream()
                            .anyMatch(dept -> dept.getIdentifier() == newId && dept != selected);
                    if (idExists) {
                        showError("Un autre département possède déjà cet ID.");
                        return;
                    }

                    selected.setName(newName);
                    selected.setIdentifier(newId);
                    affichage.refresh();
                    textid.clear();
                    textname.clear();
                } catch (NumberFormatException ex) {
                    showError("ID doit être un nombre valide.");
                }
            } else {
                showError("Veuillez sélectionner un département à modifier.");
            }
        });

        // Action Supprimer
        btnsupp.setOnAction(e -> {
            Department selected = affichage.getSelectionModel().getSelectedItem();
            if (selected != null) {
                departementList.remove(selected);
                textid.clear();
                textname.clear();
            } else {
                showError("Veuillez sélectionner un département à supprimer.");
            }
        });

        // Action Afficher
        btnaff.setOnAction(e -> affichage.setItems(filteredList));

        // Sélectionner et pré-remplir les champs
        affichage.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                textid.setText(String.valueOf(newVal.getIdentifier()));
                textname.setText(newVal.getName());
            }
        });

        // Layout de gauche (formulaire)
        vbox = new VBox(10);
        vbox.getChildren().addAll(
                new Label("ID :"), textid,
                new Label("Nom :"), textname,
                btnadd, btnmod, btnsupp, btnaff
        );

        // Layout principal
        hbox = new HBox(50);
        hbox.setStyle("-fx-padding: 10;");
        //spacer = new Region();
        //HBox.setHgrow(spacer, Priority.ALWAYS);




        // Zone principale avec filtre + table
        VBox tableZone = new VBox(10, filterField, affichage);

        hbox.getChildren().addAll(vbox,tableZone);
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void showDepartmentView(Stage stage) {
        initialize();
        PrincipalUtil.setCenterHBox(hbox);
        /*Scene scene = new Scene(hbox, 700, 400);
        stage.setTitle("Gestion des Départements");
        stage.setScene(scene);
        stage.show();*/
    }
}
