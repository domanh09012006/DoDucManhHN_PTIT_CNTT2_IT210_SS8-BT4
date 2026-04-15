package org.example.bt4;

import jakarta.validation.constraints.NotBlank;

@FieldsValueMatch(
        field = "password",
        fieldMatch = "confirmPassword",
        message = "Mat khau xac nhan khong khop!"
)
public class RegisterRequestDto {

    @NotBlank(message = "Username khong duoc de trong")
    private String username;

    @NotBlank(message = "Password khong duoc de trong")
    private String password;

    @NotBlank(message = "Confirm Password khong duoc de trong")
    private String confirmPassword;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
}