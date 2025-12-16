package com.example.annotations;

public class TestAnnotation {
	public static void main(String[] args) {
		Class<MyClass> clazz = MyClass.class;

		if (clazz.isAnnotationPresent(Author.class)) {
			Author author = clazz.getAnnotation(Author.class);
			System.out.println("Nom de l'auteur : " + author.name());
			System.out.println("Date : " + author.date());
		} else {
			System.out.println("Pas d'annotation Author présente.");
		}
	}
}
