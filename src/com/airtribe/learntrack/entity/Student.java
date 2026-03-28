package com.airtribe.learntrack.entity;

public class Student extends Person {

    private Integer id;
    private String firstName;
    private String lastName;
    private String email;
    private String batch;
    private Boolean active;

    public Student() {
    }

    public Student(Integer id, String firstName, String lastName, String email, String batch, Boolean active) {
        // super(id, firstName, lastName, email); not setting current object
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.batch = batch;
        this.active = active;
    }

    public Student(Integer id, String firstName, String lastName, String batch, Boolean active) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.batch = batch;
        this.active = active;
    }



    public Integer getId(){
        return id;
    }
    public String getFirstName(){
        return firstName;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDisplayName() {
        return "Student: " + firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return id + " " + lastName + " " + email + " " + batch + " " + active;
    }
}
