package com.pcl.pos.controller;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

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

    public void saveOnAction(ActionEvent actionEvent) {
    }
}
