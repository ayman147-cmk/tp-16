package com.example.annotations.validation;

import java.lang.reflect.Field;

public class Validator {

	public static void validate(Object obj) {
		Class<?> clazz = obj.getClass();
		Field[] fields = clazz.getDeclaredFields();

		for (Field field : fields) {
			field.setAccessible(true);

			try {
				Object value = field.get(obj);

				if (field.isAnnotationPresent(NotNull.class)) {
					NotNull notNull = field.getAnnotation(NotNull.class);
					if (value == null) {
						System.out.println("Erreur: " + notNull.message());
					}
				}

				if (field.isAnnotationPresent(Length.class) && value instanceof String) {
					Length length = field.getAnnotation(Length.class);
					String str = (String) value;
					if (str.length() < length.min() || str.length() > length.max()) {
						System.out.println("Erreur: " + length.message());
					}
				}

				if (field.isAnnotationPresent(Range.class) && value instanceof Integer) {
					Range range = field.getAnnotation(Range.class);
					int val = (Integer) value;
					if (val < range.min() || val > range.max()) {
						System.out.println("Erreur: " + range.message());
					}
				}

			} catch (IllegalAccessException e) {
				e.printStackTrace();
			}
		}
	}

	public static void main(String[] args) {
		ExampleModel model1 = new ExampleModel("Ali", 25);
		ExampleModel model2 = new ExampleModel(null, 17);

		System.out.println("Validation de model1:");
		validate(model1);

		System.out.println("\nValidation de model2:");
		validate(model2);
	}
}
