package com.example.codefest.models;

public class UserModel {
    private int user_id;
    private String first_name;
    private String last_name;
    private String contact;
    private String email;
    private String password;
    private String role;
    private String status;
    private String image;

    public UserModel(int user_id, String first_name, String last_name, String contact,
                     String email, String password, String role, String status, String image) {
        this.user_id = user_id;
        this.first_name = first_name;
        this.last_name = last_name;
        this.contact = contact;
        this.email = email;
        this.password = password;
        this.role = role;
        this.status = status;
        this.image = image;
    }

    public int getUser_id() { return user_id; }
    public String getFirst_name() { return first_name; }
    public String getLast_name() { return last_name; }
    public String getContact() { return contact; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getImage() { return image; }
}
