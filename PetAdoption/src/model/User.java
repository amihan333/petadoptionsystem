package model;

public class User {
    private String username;
    private String encryptedPassword;
    private String contact;
    private Role role;

    public User() {}

    public User(String username, String password, String contact, Role role) {
        this.username = username;
        this.encryptedPassword = password;
        this.contact = contact;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public String getEncryptedPassword() {
        return encryptedPassword;
    }

    public String getContact() {
        return contact;
    }

    public Role getRole() {
        return role;
    }
}
