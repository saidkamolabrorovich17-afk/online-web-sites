package uz.oop.tasks.model;

import uz.oop.tasks.enums.ProductUnit;

public class Product {

    private static long counter = 0;

    private long id;
    private String name;
    private double price;
    private ProductUnit productUnit;
    private double stock;

    public Product(String name, double price, ProductUnit productUnit, double stock) {
        if (name == null || name.isBlank()){
            throw new RuntimeException("Maxsulot nomi bo'sh bolmasligi kerak");
        }

        if (price <= 0){
            throw new RuntimeException("Maxsulot narxi O dan katta bolishi shart");
        }

        if (stock <= 0){
            throw new RuntimeException("Maxsulot miqdori 0 dan katta bolishi kerak");
        }
        setName(name);
        this.id = ++counter;
        setPrice(price);
        this.productUnit = productUnit;
        setStock(stock);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public ProductUnit getProductUnit() {
        return productUnit;
    }

    public void setProductUnit(ProductUnit productUnit) {
        this.productUnit = productUnit;
    }

    public double getStock() {
        return stock;
    }

    public void setStock(double stock) {
        this.stock = stock;
    }

    public long getId() {
        return id;
    }
}
