package com.example.codefest.models;

public class UserStaticModel {
    private static int user_id;
    private static String first_name;
    private static String last_name;
    private static String contact;
    private static String email;
    private static String password;
    private static String role;
    private static String status;
    private static String image;

    public UserStaticModel(int user_id, String first_name, String last_name, String contact,
                           String email, String password, String role, String status, String image) {
        UserStaticModel.user_id = user_id;
        UserStaticModel.first_name = first_name;
        UserStaticModel.last_name = last_name;
        UserStaticModel.contact = contact;
        UserStaticModel.email = email;
        UserStaticModel.password = password;
        UserStaticModel.role = role;
        UserStaticModel.status = status;
        UserStaticModel.image = image;
    }

    public static int getUser_id() { return user_id; }
    public static String getFirst_name() { return first_name; }
    public static String getLast_name() { return last_name; }
    public static String getContact() { return contact; }
    public static String getEmail() { return email; }
    public static String getPassword() { return password; }
    public static String getRole() { return role; }
    public static String getStatus() { return status; }
    public static String getImage() { return image; }

    public static void clear() {
        user_id = 0;
        first_name = null;
        last_name = null;
        contact = null;
        email = null;
        password = null;
        role = null;
        status = null;
        image = null;
    }
}
