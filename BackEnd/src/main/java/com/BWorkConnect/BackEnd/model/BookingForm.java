package com.BWorkConnect.BackEnd.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
public class BookingForm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookingid;

    // Step 1 – Worker Selection
    @NotBlank(message = "Worker name cannot be blank")
    private String workerName;

    @NotBlank(message = "Service cannot be blank")
    private String service;

    // Step 2 – Schedule
    @NotNull(message = "Date cannot be null")
    private String date;

    @NotNull(message = "Time cannot be null")
    private String time;

    // Step 3 – Location
    @NotBlank(message = "Address cannot be blank")
    private String address;

    @NotBlank(message = "Pin code cannot be blank")
    @Pattern(regexp = "^[1-9][0-9]{5}$", message = "Invalid pin code format")
    private String pinCode;

    // Step 4 – Payment
    @NotBlank(message = "Payment method cannot be blank")
    private String payment; // Cash only

    // Step 5 – Customer Email
    @NotBlank(message = "Email cannot be blank")
    @Pattern(
        regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$",
        message = "Invalid email format"
    )
    private String email; 

    // Getters and Setters
    public int getBookingid() {
        return bookingid;
    }

    public void setBookingid(int bookingid) {
        this.bookingid = bookingid;
    }

    public String getWorkerName() {
        return workerName;
    }

    public void setWorkerName(String workerName) {
        this.workerName = workerName;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }

    public String getPayment() {
        return payment;
    }

    public void setPayment(String payment) {
        this.payment = payment;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
