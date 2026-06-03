package com.example.trikastroy;

public class ObjectModel {

    int id;

    String name;
    String address;
    String status;

    public ObjectModel(
            int id,
            String name,
            String address,
            String status){

        this.id = id;
        this.name = name;
        this.address = address;
        this.status = status;
    }

    @Override
    public String toString() {
        return name;
    }
}