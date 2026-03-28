package com.airtribe.learntrack.entity;

public class Trainer extends Person {

    private Integer id;
    private String firstName;
    private String lastName;
    private String email;

    public Trainer() {
        super();
    }

    public Trainer(Integer id, String firstName, String lastName, String email) {
      super(id, firstName, lastName, email);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDisplayName() {
        return "Trainer: " + firstName + " " + lastName;
    }
}
