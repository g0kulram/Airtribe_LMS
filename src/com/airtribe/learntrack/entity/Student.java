package com.airtribe.learntrack.entity;

public class Student extends Person {
    private String department;

    public Student() {
        super();
    }

    public Student(String id, String name, String email) {
        super(id, name, email);
        this.department = "General";
    }

    public Student(String id, String name, String email, String department) {
        super(id, name, email);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + ", Department: " + department;
    }

    @Override
    public String toString() {
        return "Student [" + getDetails() + "]";
    }
}