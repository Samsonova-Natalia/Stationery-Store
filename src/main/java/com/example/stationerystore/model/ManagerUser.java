package com.example.stationerystore.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("MANAGER")
@Getter
@Setter
@NoArgsConstructor
public class ManagerUser extends User {

    private String managedStore;

    public ManagerUser(String username, String email, String managedStore) {
        super(username, email, UserRole.MANAGER);
        this.managedStore = managedStore;
    }

    @Override
    public String toString() {
        return super.toString() + ", ManagerUser{managedStore='" + managedStore + "'}";
    }
}