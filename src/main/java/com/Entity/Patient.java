package com.Entity;

import com.Enum.Gender;
import jakarta.persistence.*;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.*;
import jakarta.validation.constraints.NotNull;

import lombok.*;


@Entity
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must be under 100 characters")
    @Column(length = 100, nullable = false)
    private String name;

    @NotNull(message = "Age is required")
    @Min(value = 0, message = "Age cannot be negative")
    @Max(value = 120, message = "Invalid age")
    @Column(nullable = false)
    private Integer age;

    @NotBlank(message = "Phone number is required")
    @Size(max = 15, message = "Phone number must be under 15 digits")
    @Column(length = 15, nullable = false)
    private String phone;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 100)
    @Column(length = 100, nullable = false, unique = true)
    private String email;

    @NotBlank(message = "Password is required")
    @Column(length = 255, nullable = false)
    private String password; // BCrypt encoded

    @Column(columnDefinition = "TEXT")
    private String address;

    @NotNull(message = "Gender is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    @Size(max = 5)
    @Column(length = 5)
    private String bloodGroup;

    @Column(length = 15)
    @Size(max = 15)
    private String emergencyContact;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Patient(String phone, String password, Long id, Gender gender, String emergencyContact, String email, int age, String address) {
        this.phone = phone;
        this.password = password;
        this.id = id;
        this.gender = gender;
        this.emergencyContact = emergencyContact;
        this.email = email;
        this.age = age;
        this.address = address;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "address='" + address + '\'' +
                ", id=" + id +
                ", age=" + age +
                ", phone=" + phone +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", gender=" + gender +
                ", emergencyContact=" + emergencyContact +
                '}';
    }
}
