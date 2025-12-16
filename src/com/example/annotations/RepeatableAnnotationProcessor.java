package com.example.annotations;

public class RepeatableAnnotationProcessor {
    public static void main(String[] args) {
        Class<BuggyClass> clazz = BuggyClass.class;

        Bug[] bugs = clazz.getAnnotationsByType(Bug.class);
        for (Bug bug : bugs) {
            System.out.println("Bug ID: " + bug.id());
            System.out.println("Description: " + bug.description());
            System.out.println("Status: " + bug.status());
            System.out.println("----------------------");
        }
    }
}
