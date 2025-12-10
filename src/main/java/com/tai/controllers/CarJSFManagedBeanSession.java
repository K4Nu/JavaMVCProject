package com.tai.controllers;

import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import com.tai.data.Car;

@Named(value = "carJSFManagedBeanSession")
@SessionScoped
public class CarJSFManagedBeanSession implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<Car> carsList;

    public CarJSFManagedBeanSession() {
        carsList = new ArrayList<>();
        carsList.add(new Car(1, "Toyota", "Supra", 2019, false));
        carsList.add(new Car(2, "Honda", "Civic Type-R", 2021, false));
        carsList.add(new Car(3, "BMW", "M3", 2018, false));
        carsList.add(new Car(4, "Audi", "RS6", 2020, false));
        carsList.add(new Car(5, "Nissan", "GT-R", 2017, false));
    }

    public List<Car> getCarsList() {
        return carsList;
    }

    public void setCarsList(List<Car> carsList) {
        this.carsList = carsList;
    }

    public String addRow(Car car) {
        int indexObject = carsList.indexOf(car);
        long nextId = carsList.size() + 1;
        Car newCar = new Car((int) nextId, "", "", 0, true);
        carsList.add(indexObject + 1, newCar);
        return "";
    }

    public String delRow(Car car) {
        int indexObject = carsList.indexOf(car);
        carsList.remove(indexObject);
        return "";
    }

    public String modifyRow(Car car) {
        int indexObject = carsList.indexOf(car);
        carsList.get(indexObject).setEdited(true);
        return "";
    }

    public String saveData() {
        // Przechodzimy po wszystkich samochodach w liście
        for (Car car : carsList) {
            // Ustawiamy flagę 'edited' na false, żeby zakończyć edytowanie
            car.setEdited(false);
        }
        // Zwracamy pusty string (nawigacja nie zmienia się)
        return "";
    }


    public String refreshData() {
        carsList.clear();
        carsList.add(new Car(1, "Toyota", "Supra", 2019, false));
        carsList.add(new Car(2, "Honda", "Civic Type-R", 2021, false));
        carsList.add(new Car(3, "BMW", "M3", 2018, false));
        carsList.add(new Car(4, "Audi", "RS6", 2020, false));
        carsList.add(new Car(5, "Nissan", "GT-R", 2017, false));
        for (Car car : carsList) {
            car.setEdited(false);
        }
        return "";
    }
}