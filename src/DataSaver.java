import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<>();
        int idCounter = 1;

        do {
            String first = SafeInput.getNonZeroLenString(sc, "First Name: ");
            String last  = SafeInput.getNonZeroLenString(sc, "Last Name: ");
            String email = SafeInput.getRegExString(sc, "Email: ", "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");

            int year;
            do {
                year = SafeInput.getInt(sc, "Year of Birth (e.g. 1978): ");
                if (year < 1900 || year > 2100) {
                    System.out.println("Please enter a year between 1900 and 2100.");
                }
            } while (year < 1900 || year > 2100);

            String id = String.format("%06d", idCounter++);
            String record = String.join(", ", first, last, id, email, String.valueOf(year));
            records.add(record);

            System.out.println("Record added: " + record);
        } while (SafeInput.getYNConfirm(sc, "Add another record? (Y/N): "));

        if (records.isEmpty()) {
            System.out.println("No records to save. Exiting.");
            return;
        }

        String fileNameInput = SafeInput.getNonZeroLenString(sc, "Enter output text file name: ");
        String fileName = fileNameInput.toLowerCase().endsWith(".txt") ? fileNameInput : fileNameInput + ".txt";

        Path outFile = Paths.get(System.getProperty("user.dir"), "src", fileName);
        try (BufferedWriter writer = Files.newBufferedWriter(outFile)) {
            for (String rec : records) {
                writer.write(rec);
                writer.newLine();
            }
            System.out.println("Saved " + records.size() + " records to: " + outFile.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Failed to write file: " + e.getMessage());
            e.printStackTrace();
        }
    }
}