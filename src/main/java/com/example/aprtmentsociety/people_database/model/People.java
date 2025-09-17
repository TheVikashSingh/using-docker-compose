package com.example.aprtmentsociety.people_database.model;

import jakarta.persistence.*;

@Entity
@Table(name = "people",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"name", "caste"})
    })

public class People {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    private String caste;

    private boolean isrich;

    public People(){}

    public People(String name, String caste, boolean isrich) {
        this.name = name;
        this.caste = caste;
        this.isrich = isrich;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCaste() {
        return caste;
    }

    public void setCaste(String caste) {
        this.caste = caste;
    }

    public boolean isIsrich() {
        return isrich;
    }

    public void setIsrich(boolean isrich) {
        this.isrich = isrich;
    }
}
