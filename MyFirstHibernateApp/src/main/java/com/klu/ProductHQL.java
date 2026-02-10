package com.klu;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "product")
public class Product {

    @Id
    private int id;
    private String name;
    private String cost;

    // default constructor (mandatory)
    public Product() {}

    // constructor you are using in App.java
    public Product(int id, String name, String cost) {
        this.id = id;
        this.name = name;
        this.cost = cost;
    }

    public String getName() {
        return name;
    }

    public String getCost() {
        return cost;
    }
}
