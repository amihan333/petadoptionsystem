package model;

public class StaffRequest {
    private String username;
    private String encryptedPassword;
    private String contact;
    private String dateSubmitted;

    public StaffRequest() {}

    public StaffRequest(String username, String password, String contact) {
        this.username = username;
        this.encryptedPassword = password;
        this.contact = contact;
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

    public String getLocated() {
        return dateSubmitted;
    }
}
