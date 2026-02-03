package com.college;

public class Learner {

    private int id;
    private String name;
    private String course;
    private String email;

    public Learner(int id, String name, String course, String email) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.email = email;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public String getEmail() { return email; }
}
