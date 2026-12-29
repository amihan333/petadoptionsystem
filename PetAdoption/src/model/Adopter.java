package model;

public class Adopter {
    private String adopterId;
    private String name;
    private int age;
    private String contact;
    private String address;
    private String email;

    public Adopter(
        String adopterId,
        String name,
        int age,
        String contact,
        String address,
        String email
    ) {
        this.adopterId = adopterId;
        this.name = name;
        this.age = age;
        this.contact = contact;
        this.address = address;
        this.email = email;
    }

    // getters so ManageAdoptersPanel can read each field like Pet does
    public String getAdopterId() {
        return adopterId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getContact() {
        return contact;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }
}
