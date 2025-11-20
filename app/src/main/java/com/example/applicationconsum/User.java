package com.example.applicationconsum;

public class User {
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    private int id;
    private String name;
    private String email;

    public int getId() {return id;}
    public String getName() {return name;}
    public String getEmail() {return email;}

    public void setName(String name) {this.name = name;}
    public void setEmail(String email) {this.email = email;}
    public void setId(int id) {this.id = id;}
}
