package com.gradetracker.models;

public class Person {
    protected String name;
    protected int id;

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() { return name; }
    public int getId() { return id; }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}
