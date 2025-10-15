package com.BWorkConnect.BackEnd.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
public class Worker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int workerid;

    @NotBlank(message = "name cannot be blank")
    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "Full name can contain only alphabets and spaces")
    private String name;

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone number cannot be blank")
    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Phone number must be 10 digits")
    private String phoneNumber;

    @NotBlank(message = "Password cannot be blank")
    @Pattern(regexp = "[a-zA-Z0-9!@#$]{8,15}$", message = "Enter a strong password")
    private String password;

    @NotBlank(message = "Skills or service category cannot be blank")
    private String category;

    @PositiveOrZero(message = "Years of experience cannot be negative")
    private int yearsOfExperience;

    @PositiveOrZero(message = "Rate must be zero or positive")
    private double rate; //can be per hour/day

    private String photo;

    public int getId() {
        return workerid;
    }

    public void setId(int workerid) {
        this.workerid = workerid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}
    }
