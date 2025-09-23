package com.school;

public class Staff extends Person implements Storable {
    private String role;

    public Staff(String id, String name, String role) {
        super(id, name);
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Staff Role: " + role);
    }

    @Override
    public String toDataString() {
        return getId() + "," + getName() + "," + role;
    }
}
