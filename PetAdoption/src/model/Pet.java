package model;

public class Pet {
    private String petId;
    private String name;
    private String age;
    private String species;
    private double price;
    private String type;

    public Pet() {}

    public Pet(String petId, String name, String age, String species, double price, String type) {
        this.petId = petId;
        this.name = name;
        this.age = age;
        this.species = species;
        this.price = price;
        this.type = type;
    }

    public String getPetId() {
        return petId;
    }

    public String getName() {
        return name;
    }

    public String getAge() {
        return age;
    }

    public String getSpecies() {
        return species;
    }

    public double getPrice() {
        return price;
    }

    public String getType() {
        return type;
    }
}
