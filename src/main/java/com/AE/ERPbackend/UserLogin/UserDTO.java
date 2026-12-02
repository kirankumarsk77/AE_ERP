package com.AE.ERPbackend.UserLogin;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserDTO {

    @NotBlank(message = "username is required")
    private String username;

    @NotBlank(message = "password is required")
    private String password;

    private String role;

    private String id;
    /*
     * public String getUsername() {
     * return username;
     * }
     * 
     * public String getPassword() {
     * return password;
     * }
     * 
     * public void setUsername(String username) {
     * this.username = username;
     * }
     * 
     * public void setPassword(String password) {
     * this.password = password;
     * 
     * 
     * }
     */

}
