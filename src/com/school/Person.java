package com.school;

public abstract class Person {
    private static int nextId = 1;
    private final int id;
    private String name;

    public Person(String name) {
        this.id = nextId++;
        this.name = name != null ? name : "";
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name != null ? name : "";
    }

    @Override
    public String toString() {
        return "Person{id=" + id + ", name='" + name + "'}";
    }
}

