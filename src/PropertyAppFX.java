/*
 * Class: CMSC203 30295
 * Instructor: Professor Grigoriy Grinberg
 * Description: JavaFX GUI application for the Property Management Application.
 *              Allows the user to add properties via text fields and view
 *              all properties and total rent via buttons.
 * Due: 03/30/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Nebyou Asrat
 */

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class PropertyAppFX extends Application {

    private ManagementCompany company;

    // Input fields
    private TextField fieldPropertyName;
    private TextField fieldCity;
    private TextField fieldRent;
    private TextField fieldOwner;
    private TextArea displayArea;

    // Status Label will be used for showing certain errors
    private Label statusLabel;

    
    
    public static void main(String[] args) {
        launch(args);
    }   
    
    
    

    @Override
    public void start(Stage primaryStage) {

        company = new ManagementCompany("My Company", "TAX-0000");

        Label lblName = new Label("Property Name:");
        Label lblCity = new Label("City:");
        Label lblRent = new Label("Rent Amount:");
        Label lblOwner = new Label("Owner:");

        fieldPropertyName = new TextField();
        fieldCity = new TextField();
        fieldRent = new TextField();
        fieldOwner = new TextField();

        Button btnAdd = new Button("Add Property");
        Button btnShowAll = new Button("Show All Properties");
        Button btnTotalRent = new Button("Show Total Rent");

        btnAdd.setMaxWidth(Double.MAX_VALUE);
        btnShowAll.setMaxWidth(Double.MAX_VALUE);
        btnTotalRent.setMaxWidth(Double.MAX_VALUE);
        
        displayArea = new TextArea();
        displayArea.setEditable(false);
        displayArea.setPrefHeight(500);

        statusLabel = new Label("");
        


        
        GridPane inputGrid = new GridPane();
        inputGrid.setHgap(10);
        inputGrid.setVgap(8);
        inputGrid.setPadding(new Insets(10));

        inputGrid.add(lblName, 0, 0);
        inputGrid.add(fieldPropertyName, 1, 0);
        inputGrid.add(lblCity, 0, 1);
        inputGrid.add(fieldCity, 1, 1);
        inputGrid.add(lblRent, 0, 2);
        inputGrid.add(fieldRent, 1, 2);
        inputGrid.add(lblOwner, 0, 3);
        inputGrid.add(fieldOwner, 1, 3);



        HBox buttonBox = new HBox(8, btnAdd, btnShowAll, btnTotalRent);
        buttonBox.setPadding(new Insets(10));

        
        
        // Main layout
        VBox root = new VBox(10,
                new Label("Property Management Application"),
                inputGrid,
                buttonBox,
                statusLabel,
                new Label("Output:"),
                displayArea);
        root.setPadding(new Insets(15));
        root.setAlignment(Pos.TOP_LEFT);

        
        
        btnAdd.setOnAction(e -> handleAddProperty());
        btnShowAll.setOnAction(e -> handleShowAll());
        btnTotalRent.setOnAction(e -> handleTotalRent());

        
        

        Scene scene = new Scene(root, 720, 580);
        primaryStage.setTitle("Property Management");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    
    
 
    
    
    
    /**
     * Handles the "Add Property" button click.
     * Reads input fields, validates them, creates a Property, and adds it to the company.
     */
    private void handleAddProperty() {
        String name  = fieldPropertyName.getText().trim();
        String city  = fieldCity.getText().trim();
        String owner = fieldOwner.getText().trim();
        String rentStr = fieldRent.getText().trim();

        // Check if there are empty fields
        if (name.isEmpty() || city.isEmpty() || owner.isEmpty() || rentStr.isEmpty()) {
            statusLabel.setText("Error: all fields must be filled in.");
            statusLabel.setStyle("-fx-text-fill: red;");
            return;
        }


        // Validate rent since it must be a valid number

        double rent;
        try {
            rent = Double.parseDouble(rentStr);
        } catch (Exception ex) {
            statusLabel.setText("Error: rent amount must be a valid number.");
            statusLabel.setStyle("-fx-text-fill: red;");
            return;
        }        
        
        

        // Add property to the company
        Property newProp = new Property(name, city, rent, owner);
        int result = company.addProperty(newProp);

        if (result == -1) {
            statusLabel.setText("Error: property list is full (max " + ManagementCompany.MAX_PROPERTIES + ").");
            statusLabel.setStyle("-fx-text-fill: red;");
        } else {
            displayArea.appendText("Property added at index " + result + ".\n\n");
            statusLabel.setText("");
        }
    }

    /**
     * Handles the "Show All Properties" button click.
     * Displays the full company summary in the text area.
     */
    private void handleShowAll() {
        if (company.getPropertyCount() == 0) {
            displayArea.appendText("No properties have been added yet. \n\n");
        } else {
            displayArea.appendText(company.toString() + "\n\n");
        }
    }

    /**
     * Handles the "Show Total Rent" button click.
     * Displays only the total rent in the text area.
     */
    private void handleTotalRent() {
        displayArea.appendText("Total Rent: $" + company.totalRent() + "\n\n");
    }
    
}