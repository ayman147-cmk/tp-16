package com.example.annotations.validation;

public class TestValidation {

	public static void main(String[] args) {
		Utilisateur user1 = new Utilisateur("Ahmed", "ahmed@example.com", 30);

		Utilisateur user2 = new Utilisateur("Al", null, 15);

		System.out.println("Validation de user1:");
		Validator.validate(user1);

		System.out.println("\nValidation de user2:");
		Validator.validate(user2);
	}
}
