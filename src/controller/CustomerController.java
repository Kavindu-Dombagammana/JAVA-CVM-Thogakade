package controller;

import Model.Customer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class CustomerController {
    public TextField txtName;
    public TextField txtPhoneNo;
    public TextField txtAddress;
    public TextField txtEmail;
    public TableView tblCustomerView;
    public TableColumn colName;
    public TableColumn colPhoneNo;
    public TableColumn colEmail;
    public TableColumn colAddress;

    ArrayList<Customer> customerArrayList = new ArrayList<Customer>();
    public void btnAddCustomerOnAction(ActionEvent actionEvent) {
        String name = txtName.getText();
        String phoneNo = txtPhoneNo.getText();
        String email = txtEmail.getText();
        String address = txtAddress.getText();
        Customer customer = new Customer(name,phoneNo,email,address);
        customerArrayList.add(customer);
        loadTable();
    }

    public void btnLoadCustomerOnAction(ActionEvent actionEvent) {
        loadTable();
    }

    private void loadTable(){
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colPhoneNo.setCellValueFactory(new PropertyValueFactory<>("phoneNo"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));

        ObservableList<Customer> customerObservableList = FXCollections.observableArrayList();

        customerArrayList.forEach(customer -> {
            customerObservableList.add(customer);
        });
        tblCustomerView.setItems(customerObservableList);
    }


}
