package com.mycompany.login;

public class Usuario {
    private String username;
    private String password;
    private int accessLevel; 
    private boolean isActive;

    public Usuario(String username, String password, int accessLevel, boolean isActive) {
        this.username = username;
        this.password = password;
        this.accessLevel = accessLevel;
        this.isActive = isActive;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public int getAccessLevel() { return accessLevel; }
    public boolean isActive() { return isActive; }
    
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setActive(boolean active) { this.isActive = active; }
}