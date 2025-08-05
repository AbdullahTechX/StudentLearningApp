package com.example.project;

public class UserModel {
    public String username;
    public String email;

    public UserModel() {} // Required for Firebase

    public UserModel(String username, String email) {
        this.username = username;
        this.email = email;
    }
}



