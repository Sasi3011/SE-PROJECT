package com.example.beverageservice.beverage.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
@Table(name = "beverages")
public class Beverage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String type;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;
    @Column(nullable = false)
    private Boolean available = true;
    public Beverage() { }
    public Beverage(String name, String type, BigDecimal price, Boolean available) {
        this.name = name;
        this.type = type;
        this.price = price;
        this.available = available;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public BigDecimal getPrice() { return price; }
    public Boolean getAvailable() { return available; }
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setType(String type) { this.type = type; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public void setAvailable(Boolean available) { this.available = available; }
}