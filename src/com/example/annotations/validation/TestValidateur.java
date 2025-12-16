package com.example.annotations.validation;

import java.util.List;

public class TestValidateur {

	public static void main(String[] args) {
		Utilisateur user1 = new Utilisateur("Ahmed", "ahmed@example.com", 30);

		Utilisateur user2 = new Utilisateur("Al", null, 15);

		System.out.println("Validation de user1:");
		List<String> erreurs1 = Validateur.valider(user1);
		if (erreurs1.isEmpty()) {
			System.out.println("Aucune erreur trouvée !");
		} else {
			erreurs1.forEach(System.out::println);
		}

		System.out.println("\nValidation de user2:");
		List<String> erreurs2 = Validateur.valider(user2);
		if (erreurs2.isEmpty()) {
			System.out.println("Aucune erreur trouvée !");
		} else {
			erreurs2.forEach(System.out::println);
		}
	}
}
