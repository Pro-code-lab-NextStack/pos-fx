package com.pcl.pos.controller;

import com.pcl.pos.bo.custom.CategoryBo;
import com.pcl.pos.bo.custom.impl.CategoryBoImpl;
import com.pcl.pos.dto.request.CategoryRequestDto;
import com.pcl.pos.dto.response.ResponseCategoryDto;
import com.pcl.pos.view.tm.CategoryTm;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

public class CategoryManagementFormController {
    public AnchorPane ctrManagementContext;
    public TextField txtCtrName;
    public TextField txtDscrptn;
    public TableView <CategoryTm>tblCategory;
    public TableColumn<CategoryTm,String> colId;
    public TableColumn <CategoryTm,String>colCtrName;
    public TableColumn<CategoryTm,String> colDscrptn;
    public TableColumn <CategoryTm, Date>colCrtdAt;
    public TableColumn<CategoryTm,Button> colOption;
    public Button btnSave;
    public Label lblCatId;

    CategoryBo categoryBo=new CategoryBoImpl();
    public void initialize(){
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCtrName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colDscrptn.setCellValueFactory(new PropertyValueFactory<>("description"));
        colCrtdAt.setCellValueFactory(new PropertyValueFactory<>("date"));
        colOption.setCellValueFactory(new PropertyValueFactory<>("btn"));
        loadCategoryTableData();
        tblCategory.getSelectionModel().selectedItemProperty()
                .addListener((
                        observable,oldValue,newValue)->{
                    if (newValue!=null){
                        setData((CategoryTm)newValue);
                    }
                });
    }

    private void setData(CategoryTm newValue) {
        lblCatId.setText(newValue.getId());
        txtDscrptn.setText(newValue.getDescription());
        txtCtrName.setText(newValue.getName());
        btnSave.setText("Update Category");
    }

    private void loadCategoryTableData() {
        try {
       List <ResponseCategoryDto> dtoList =categoryBo.findAll();
            ObservableList<CategoryTm> categoryTms= FXCollections.observableArrayList();

            for (ResponseCategoryDto dto:dtoList){
                Button btn=new Button("Delete");
                categoryTms.add(new CategoryTm(
                        dto.getId(),
                        dto.getName(),
                        dto.getDescription(),
                        dto.getDate(),
                        btn
                ));
                btn.setOnAction((event->{
                    Alert alert=new Alert(Alert.AlertType.CONFIRMATION,"Are you sure",
                            ButtonType.YES,ButtonType.NO);
                    alert.showAndWait();
                    if (alert.getResult().equals(ButtonType.YES)){
                        try {
                           boolean isDeleted= categoryBo.delete(dto.getId());
                           if (isDeleted){
                               new Alert(Alert.AlertType.INFORMATION,"Deleted "+dto.getName()).show();
                                loadCategoryTableData();
                           }
                        }catch (SQLException | ClassNotFoundException e){
                            new Alert(Alert.AlertType.WARNING,"Failed.... ").show();

                        }
                      
                    }
                }));
            }
            tblCategory.setItems(categoryTms);

        }catch (SQLException | ClassNotFoundException  e){
            new Alert(Alert.AlertType.WARNING,"FAILED TO LOAD TABLE DATA....");
        }
    }

    public void saveOnAction(ActionEvent actionEvent) {

        try {
            if (btnSave.getText().trim().equals("Save Category")){
               boolean isSaved =categoryBo.save(new CategoryRequestDto(
                       txtCtrName.getText(),
                       txtDscrptn.getText(),
                        null
                ));
               if (isSaved){
                   new Alert(Alert.AlertType.INFORMATION,"Category Created "+txtCtrName.getText()).show();
                   clearFields();
                   loadCategoryTableData();
               }else {
                   new Alert(Alert.AlertType.WARNING,"Something went wrong.... ").show();

               }


            }else {
                boolean isUpdated=categoryBo.update(new CategoryRequestDto(
                        txtCtrName.getText(),
                        txtDscrptn.getText(),
                        null
                ),lblCatId.getText());
                if (isUpdated){
                    new Alert(Alert.AlertType.INFORMATION,"Category Updated "+txtCtrName).show();
                    clearFields();
                    loadCategoryTableData();
                    btnSave.setText("Save Category");

                }else {
                    new Alert(Alert.AlertType.WARNING,"Something went wrong.... ").show();

                }
            }

        }catch (SQLException | ClassNotFoundException e){
            new Alert(Alert.AlertType.ERROR,e.getMessage()).show();
        }
    }
    public void clearFields(){
        txtCtrName.clear();
        txtDscrptn.clear();
        lblCatId.setText("");
    }
}
