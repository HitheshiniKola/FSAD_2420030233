/*package com.klu;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "product")
public class Product {

    @Id
    private int id;
    private String name;
    private String cost;

    // ✅ DEFAULT CONSTRUCTOR (MANDATORY for Hibernate)
    public Product() {
    }

    // ✅ PARAMETERIZED CONSTRUCTOR (FOR YOUR App.java)
    public Product(int id, String name, String cost) {
        this.id = id;
        this.name = name;
        this.cost = cost;
    }

    // getters & setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getCost() {
        return cost;
    }
    public void setCost(String cost) {
        this.cost = cost;
    }
}*/



package com.klu;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "product")
public class Product {

    @Id
    private int id;
    private String name;
    private String description;
    private int price;
    private int quantity;

    // ✅ Default constructor (MANDATORY for Hibernate)
    public Product() {
    }

    // ✅ Parameterized constructor (USED in ProductHQL.java)
    public Product(int id, String name, String description, int price, int quantity) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }

    // getters & setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    @Override
    public String toString() {
        return "Product [id=" + id +
               ", name=" + name +
               ", description=" + description +
               ", price=" + price +
               ", quantity=" + quantity + "]";
    }

}
