package com.school;

/**
 * Base class for all people in the school.
 * Provides a shared auto-increment id and a polymorphic display hook.
 */
public abstract class Person {
    private static int nextId = 1;
    private final int id;
    private final String name;

    public Person(String name) {
        this.id = nextId++;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    /**
     * Polymorphic display method - subclasses may override to show more details.
     */
    public void displayDetails() {
        System.out.println(getClass().getSimpleName() + " ID: " + id + ", Name: " + name);
    }
}
