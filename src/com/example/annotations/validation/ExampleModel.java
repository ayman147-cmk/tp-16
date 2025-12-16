package com.example.annotations.validation;

public class ExampleModel {

    @NotNull(message = "Le nom ne peut pas être null")
    @Length(min = 3, max = 20, message = "Le nom doit avoir entre 3 et 20 caractères")
    private String nom;

    @Range(min = 18, max = 65, message = "L'âge doit être entre 18 et 65")
    private int age;

    public ExampleModel(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }

    // Getters
    public String getNom() { return nom; }
    public int getAge() { return age; }
}
