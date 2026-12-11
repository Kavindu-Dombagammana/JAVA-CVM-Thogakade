package controller;

import Model.Customer;
import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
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
        System.out.println(customerArrayList);
    }

    public void btnLoadCustomerOnAction(ActionEvent actionEvent) {

    }


}
