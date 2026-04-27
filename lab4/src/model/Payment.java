package model;

import java.io.Serializable;
import java.time.LocalDate;

public class Payment implements Serializable {
    private String surname;
    private String address;
    private String service;
    private LocalDate date;
    private int amount;

    public Payment() {
    }

    public Payment(String surname, String address, String service, LocalDate date, int amount) {
        this.surname = surname;
        this.address = address;
        this.service = service;
        this.date = date;
        this.amount = amount;
    }

    // Геттери і сеттери
    public String getSurname() { return surname; }
    public String getAddress() { return address; }
    public String getService() { return service; }
    public LocalDate getDate() { return date; }
    public int getAmount() { return amount; }

    public void setSurname(String surname) { this.surname = surname; }
    public void setAddress(String address) { this.address = address; }
    public void setService(String service) { this.service = service; }
    public void setDate(LocalDate date) { this.date = date; }
    public void setAmount(int amount) { this.amount = amount; }

    @Override
    public String toString() {
        return surname + ", " + address + ", " + service + ", " + date + ", " + amount;
    }
}