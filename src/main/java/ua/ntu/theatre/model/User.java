package ua.ntu.theatre.model;
public record User(long id, String fullName, String email, String role) {public long getId(){return id;}public String getFullName(){return fullName;}public String getEmail(){return email;}public String getRole(){return role;}}
