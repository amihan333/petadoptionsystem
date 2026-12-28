package manager;

import java.io.*;
import java.util.*;

import model.Pet;

public class PetManager {

    private final ArrayList<Pet> pets = new ArrayList<>();
    
    //regex patterns for validation
    private static final String PET_NAME_PATTERN = "^\\p{L}+\\.?(?:[ '-]\\p{L}+\\.?)*$";

    private void loadPetsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("src\\data\\pets.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String petData[] = line.split("\\|", -1);
                
                String petId = petData[0];
                String petName = petData[1];
                String petAge = petData[2];
                String species = petData[3];
                Double price = Double.parseDouble(petData[4]);
                String petType = petData[5];

                pets.add(new Pet(petId, petName, petAge, species, price, petType));
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private boolean savePetsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src\\data\\pets.txt", true))) {
            for (Pet pet: pets) {
                String petId = pet.getPetId();
                String petName = pet.getName();
                String petAge = pet.getAge();
                String species = pet.getSpecies();
                double price = pet.getPrice();
                String petType = pet.getType();

                String line = petId + "|" + petName + "|" + petAge + "|" + species + "|" + price + "|" + petType;
                writer.write(line);;
                writer.newLine();
                return true;
            }            
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    public boolean validatePetName(String petName) {
        return petName.matches(PET_NAME_PATTERN);
    }

    public boolean validatePetAge(String petAge) {
        try {
            double age = Double.parseDouble(petAge.trim());
            if (age % 1 != 0) {
                return false;
            }

            if (age > 100) {
                return false;
            }

            return age > 0;

        } catch (NumberFormatException e) {
            return false;
        }
    }

    public boolean validatePetPrice(String petPrice) {
        try {
            double price = Double.parseDouble(petPrice.trim());
            if (price > 100000) {
                return false;
            } 

            return price > 0;
        
        } catch (NumberFormatException e) {
            return false;
        } 
    }

    public int generateNewPetId() {
        // initialize variable
        int newId = 1;

        try {
            File file = new File("src\\data\\counter\\pet_counter.txt");

            if (file.exists()) {
                Scanner scanner = new Scanner(file);

                if (scanner.hasNextInt()) {
                newId = scanner.nextInt();
                }

                scanner.close();
            }

            FileWriter writer = new FileWriter(file);
            writer.write(String.valueOf(newId + 1));
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
        return newId;
    }

    public void addPet() {

    }
}
