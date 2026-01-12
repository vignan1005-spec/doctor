package com.example.doctor.entities;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "specializations")
public class Specialization {

    @Id
    @Column(columnDefinition = "BINARY(16)")
    private UUID id = UUID.randomUUID();

    @Column(nullable = false, unique = true)
    private String name;

    public Specialization() {
    }

    public Specialization(String name) {
        this.name = name;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

