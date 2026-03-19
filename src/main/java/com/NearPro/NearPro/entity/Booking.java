package com.NearPro.NearPro.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String serviceType;

    private String slotTime;

    private String status; // PENDING, CONFIRMED, DONE

    private double price;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private User customer;

    @ManyToOne
    @JoinColumn(name = "provider_id")
    private User provider;

    // Getters & Setters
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

    public User getCustomer() { return customer; }
    public void setCustomer(User customer) {
        this.customer = customer;
    }

    public User getProvider() { return provider; }
    public void setProvider(User provider) {
        this.provider = provider;
    }
}