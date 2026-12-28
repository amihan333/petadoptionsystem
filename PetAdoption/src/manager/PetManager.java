package manager;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class PetManager {
    
    //regex patterns for validation
    private static final String PET_NAME_PATTERN = "^\\p{L}+\\.?(?:[ '-]\\p{L}+\\.?)*$";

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
