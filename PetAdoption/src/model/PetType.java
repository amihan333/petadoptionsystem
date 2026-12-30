package model;

public enum PetType {
    CAT ("Cat"),
    DOG ("Dog"),
    RABBIT ("Rabbit"),
    HAMSTER ("Hamster"),
    GUINEA_PIG ("Guinea Pig"),
    BIRD ("Bird"),
    FISH ("Fish"),
    TURTLE ("Turtle");

    private final String label;

    PetType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
;}
