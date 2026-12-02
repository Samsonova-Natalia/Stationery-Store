package com.example.stationerystore.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("ADMIN")
@Getter
@Setter
@NoArgsConstructor
public class AdminUser extends User {

    private String department;

    public AdminUser(String username, String email, String department) {
        super(username, email, UserRole.ADMIN);
        this.department = department;
    }

    @Override
    public String toString() {
        return super.toString() + ", AdminUser{department='" + department + "'}";
    }
}