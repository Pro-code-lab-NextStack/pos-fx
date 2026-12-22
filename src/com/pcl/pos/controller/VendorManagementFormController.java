package com.pcl.pos.controller;

import com.pcl.pos.bo.SuperBo;
import com.pcl.pos.bo.custom.VendorBo;
import com.pcl.pos.bo.custom.impl.VendorBoImpl;
import com.pcl.pos.dto.request.VendorRequestDto;
import com.pcl.pos.dto.response.VendorResponseDto;
import com.pcl.pos.view.tm.VendorTm;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.sql.SQLException;
import java.util.List;

public class VendorManagementFormController {
    public AnchorPane context;
    public TextField txtName;
    public TextField txtContactNumber;
    public TableView<VendorTm> tblVendor;
    public TableColumn <VendorTm,String>colId;
    public TableColumn <VendorTm,String>colName;
    public TableColumn <VendorTm,String>colAddress;
    public TableColumn<VendorTm,Button> colOption;
    public Button btnSave;
    public TextField txtAddress;
    public Label lblId;
    VendorBo vendorBo=new VendorBoImpl();

    public void initialize(){
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colOption.setCellValueFactory(new PropertyValueFactory<>("btn"));

        setTableData();

        tblVendor.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {



                    if (newValue != null) {
                        setData(newValue);
                    }
                }
        );
    }

    private void setData(VendorTm newValue) {

        lblId.setText(newValue.getId());
        txtName.setText(newValue.getName());
        txtAddress.setText(newValue.getAddress());
        txtContactNumber.setText(newValue.getContact());
        btnSave.setText("Update Vendor");

    }

    private void setTableData() {
        try {

            List<VendorResponseDto> dtoList = vendorBo.getAll();
            ObservableList<VendorTm> vendorTms= FXCollections.observableArrayList();
            for (VendorResponseDto v:dtoList){

                Button btn=new Button("Delete");
                vendorTms.add(new VendorTm(
                        v.getId(),
                        v.getName(),
                        v.getAddress(),
                        v.getPhone(),
                        btn
                ));
                btn.setOnAction((event->{
                    Alert alert=new Alert(Alert.AlertType.CONFIRMATION,"Are you sure",
                            ButtonType.YES,ButtonType.NO);
                    alert.showAndWait();
                    if (alert.getResult()==ButtonType.YES){
                        try {
                            boolean isDeleted=vendorBo.delete(v.getId());
                            if (isDeleted){
                                new Alert(Alert.AlertType.INFORMATION,"Vendor Deleted").show();
                                setTableData();
                            }
                        } catch (SQLException e) {
                            throw new RuntimeException(e);
                        } catch (ClassNotFoundException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }));

            }
            tblVendor.setItems(vendorTms);

        }catch (SQLException|ClassNotFoundException e){
            e.printStackTrace();
        }
    }

    public void saveOnAction(ActionEvent actionEvent) {
        try {
            if (btnSave.getText().trim().equals("Save Vendor")){
               boolean isSaved= vendorBo.save(new VendorRequestDto(
                        txtName.getText()
                        ,txtContactNumber.getText()
                        ,txtAddress.getText()));
               if (isSaved){
                   setTableData();
                   clearFields();
                   new Alert(Alert.AlertType.INFORMATION,"Vendor Saved "+txtName.getText());
               }
            }else {
               boolean isUpdated= vendorBo.update(new VendorRequestDto(
                        txtName.getText()
                        ,txtContactNumber.getText()
                        ,txtAddress.getText()),lblId.getText());

               if (isUpdated){
                   setTableData();
                   btnSave.setText("Save Vendor");
                   new Alert(Alert.AlertType.INFORMATION,"Vendor Updated").show();
                   lblId.setText("");
                   clearFields();
               }
            }
        }catch (SQLException|ClassNotFoundException e){
            new Alert(Alert.AlertType.ERROR, e.getMessage()).show();
        }

    }
    public void clearFields(){
        txtContactNumber.clear();
        txtAddress.clear();
        txtName.clear();
        lblId.setText("");
    }
}
