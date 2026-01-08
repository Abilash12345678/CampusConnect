package com.myproject.dto;

public class SignupDTO {
    private String username;  // ✅ updated field name
    private String email;
    private String password;

    public SignupDTO() {}

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {  // ✅ updated setter
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "SignupDTO [username=" + username + ", email=" + email + ", password=" + password + "]";
    }
}
