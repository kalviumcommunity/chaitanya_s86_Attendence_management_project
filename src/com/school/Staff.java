package com.school;

public class Staff extends Person implements Storable {
    private String department;

    public Staff(String name) {
        super(name);
        this.department = "";
    }

    public Staff(String name, String department) {
        super(name);
        this.department = department != null ? department : "";
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department != null ? department : "";
    }

    @Override
    public String toDataString() {
        return getId() + "," + getName() + "," + department;
    }

    public void displayStaff() {
        System.out.println("Staff ID: " + getId() + ", Name: " + getName() + 
                         (department.isEmpty() ? "" : ", Department: " + department));
    }
}

