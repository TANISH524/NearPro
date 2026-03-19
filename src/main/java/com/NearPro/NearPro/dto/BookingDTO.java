package com.NearPro.NearPro.dto;

public class BookingDTO {

    private int id;
    private String serviceType;
    private String slotTime;
    private String status;
    private double price;
    private UserDTO customer;
    private UserDTO provider;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getSlotTime() { return slotTime; }
    public void setSlotTime(String slotTime) {
        this.slotTime = slotTime;
    }

    public String getStatus() { return status; }
    public void setStatus(String status) {
        this.status = status;
    }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public UserDTO getCustomer() { return customer; }
    public void setCustomer(UserDTO customer) {
        this.customer = customer;
    }

    public UserDTO getProvider() { return provider; }
    public void setProvider(UserDTO provider) {
        this.provider = provider;
    }
}