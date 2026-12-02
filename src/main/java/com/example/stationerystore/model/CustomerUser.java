package com.example.stationerystore.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("CUSTOMER")
@Getter
@Setter
@NoArgsConstructor
public class CustomerUser extends User {

    private int loyaltyPoints;

    public CustomerUser(String username, String email, int loyaltyPoints) {
        super(username, email, UserRole.CUSTOMER);
        this.loyaltyPoints = loyaltyPoints;
    }

    @Override
    public String toString() {
        return super.toString() + ", CustomerUser{loyaltyPoints=" + loyaltyPoints + "}";
    }
}