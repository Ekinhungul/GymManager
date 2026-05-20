package com.gym.model;

public class Member {
    private int id;
    private String name;
    private String phone;
    private int packageId;
    private int trainerId;
    private String startDate;

    public Member() {
    }

    public Member(int id, String name, String phone, int packageId, int trainerId, String startDate) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.packageId = packageId;
        this.trainerId = trainerId;
        this.startDate = startDate;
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

    public int getPackageId() {
        return packageId;
    }

    public int getTrainerId() {
        return trainerId;
    }

    public String getStartDate() {
        return startDate;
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

    public void setPackageId(int packageId) {
        this.packageId = packageId;
    }

    public void setTrainerId(int trainerId) {
        this.trainerId = trainerId;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    @Override
    public String toString() {
        return "Member{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", packageId=" + packageId +
                ", trainerId=" + trainerId +
                ", startDate='" + startDate + '\'' +
                '}';
    }
}
