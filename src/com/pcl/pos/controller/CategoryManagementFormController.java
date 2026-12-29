package com.pcl.pos.controller;

import com.pcl.pos.bo.custom.CategoryBo;
import com.pcl.pos.bo.custom.impl.CategoryBoImpl;
import com.pcl.pos.dto.request.CategoryRequestDto;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;

import java.sql.SQLException;

public class CategoryManagementFormController {
    public AnchorPane ctrManagementContext;
    public TextField txtCtrName;
    public TextField txtDscrptn;
    public TableView tblCategory;
    public TableColumn colId;
    public TableColumn colCtrName;
    public TableColumn colDscrptn;
    public TableColumn colCrtdAt;
    public TableColumn colOption;
    public Button btnSave;
    public Label lblCatId;

    CategoryBo categoryBo=new CategoryBoImpl();

    public void saveOnAction(ActionEvent actionEvent) {
        try {
            if (btnSave.getText().trim().equals("Save Category")){
               boolean isSaved =categoryBo.save(new CategoryRequestDto(
                       txtCtrName.getText(),
                       txtDscrptn.getText(),
                        null
                ));
               if (isSaved){
                   new Alert(Alert.AlertType.INFORMATION,"Category Created "+txtCtrName).show();
                   clearFields();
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
    }
}
