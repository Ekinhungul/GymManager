package com.gym.model;

public class Package {
    private int id;
    private String name;
    private int durationDays;
    private double price;

    public Package() {
    }

    public Package(int id, String name, int durationDays, double price) {
        this.id = id;
        this.name = name;
        this.durationDays = durationDays;
        this.price = price;
    }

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

    public int getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(int durationDays) {
        this.durationDays = durationDays;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Package{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", durationDays=" + durationDays +
                ", price=" + price +
                '}';
    }
}
