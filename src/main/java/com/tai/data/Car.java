package com.tai.data;

public class Car {
    
    private int id;
    private String make;
    private String model;
    private int year;
    private boolean edited;

    public Car(int id, String make, String model, int year, boolean edited) {
        this.id = id;
        this.make = make;
        this.model = model;
        this.year = year;
        this.edited = edited;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean isEdited() {
        return edited;
    }

    public void setEdited(boolean edited) {
        this.edited = edited;
    }
}
