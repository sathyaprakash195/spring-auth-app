package com.sathya.spring_auth_app.dto;
public class PasswordResetRequestBody {
    private String token;
    private String password;

    public PasswordResetRequestBody() {
    }

    public PasswordResetRequestBody(String token, String password) {
        this.token = token;
        this.password = password;
    }

    public String getToken() {
        return token;
    }
    public void setToken(String token) {
        this.token = token;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
}
