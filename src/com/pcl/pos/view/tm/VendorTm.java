package com.pcl.pos.view.tm;

import javafx.scene.control.Button;

public class VendorTm {
    private String id;
    private String name;
    private String address;
    private String contact;
    private Button btn;

    @Override
    public String toString() {
        return "VendorTm{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", contact='" + contact + '\'' +
                ", btn=" + btn +
                '}';
    }

    public VendorTm() {
    }

    public VendorTm(String id, String name, String address, String contact,Button btn) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.contact=contact;
        this.btn = btn;
    }
    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Button getBtn() {
        return btn;
    }

    public void setBtn(Button btn) {
        this.btn = btn;
    }
}
