package com.example.beverageservice.beverage.dto;
import java.math.BigDecimal;
public class BeverageDto {
    private Long id;
    private String name;
    private String type;
    private BigDecimal price;
    private Boolean available;
    public BeverageDto() { }
    public BeverageDto(Long id, String name, String type, BigDecimal price, Boolean available) {
        this.id = id;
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