package manager;

import java.io.*;
import java.util.*;
import model.Adopter;

public class AdopterManager {

    private final ArrayList<Adopter> adopters = new ArrayList<>();

    // regex patterns for validation
    private final String ADOPTER_NAME_PATTERN = "^\\p{L}+\\.?(?:[ '-]\\p{L}+\\.?)*$";

    public AdopterManager() {
        loadAdoptersFromFile();
    }

    private void loadAdoptersFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("src\\data\\adopters.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String adopterData[] = line.split("\\|", -1);

                String adopterId = adopterData[0];
                String name = adopterData[1];
                int age = Integer.parseInt(adopterData[2].trim());
                String contact = adopterData[3];
                String address = adopterData[4];
                String email = adopterData[5];

                adopters.add(new Adopter(adopterId, name, age, contact, address, email));
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private boolean saveAdoptersToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src\\data\\adopters.txt"))) {
            for (Adopter adopter : adopters) {
                String adopterId = adopter.getAdopterId();
                String name = adopter.getName();
                int age = adopter.getAge();
                String contact = adopter.getContact();
                String address = adopter.getAddress();
                String email = adopter.getEmail();

                String line = adopterId + "|" + name + "|" + age + "|" + contact + "|" + address + "|" + email;
                writer.write(line);
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    public ArrayList<Adopter> getAdopterData() {
        return adopters;
    }

    public boolean validateAdopterName(String name) {
        return name.matches(ADOPTER_NAME_PATTERN);
    }

    public boolean validateAdopterAge(String ageText) {
        try {
            int age = Integer.parseInt(ageText.trim());
            return age > 0 && age <= 120;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private String generateNewAdopterId() {
        // initialize variable
        int newId = 1;

        try {
            File file = new File("src\\data\\counter\\adopter_id_counter.txt");

            // read from counter file
            if (file.exists()) {
                Scanner scanner = new Scanner(file);

                if (scanner.hasNextInt()) {
                    newId = scanner.nextInt();
                }

                scanner.close();
            }

            // increment counter
            FileWriter writer = new FileWriter(file);
            writer.write(String.valueOf(newId + 1));
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
        return String.valueOf(newId);
    }

    public void addAdopter(String name, String ageText, String contact, String address, String email) {
        String adopterId = generateNewAdopterId();
        int age = Integer.parseInt(ageText.trim());
        adopters.add(new Adopter(adopterId, name, age, contact, address, email));
        saveAdoptersToFile();
    }

}
