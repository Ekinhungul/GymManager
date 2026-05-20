package com.gym.model;

public class Trainer {
    private int id;
    private String name;
    private String phone;
    private String specialty;

    public Trainer() {
    }

    public Trainer(int id, String name, String phone, String specialty) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.specialty = specialty;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    @Override
    public String toString() {
        return "Trainer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", specialty='" + specialty + '\'' +
                '}';
    }
}
