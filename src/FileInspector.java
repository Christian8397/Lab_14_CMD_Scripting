import javax.swing.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileInspector
{
    public static void main(String[] args)
    {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;

        try {
            File workingDirectory = new File(System.getProperty("user.dir"));
            chooser.setCurrentDirectory(workingDirectory);

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();

                int lineCount = 0;
                long wordCount = 0;
                long charCount = 0;

                System.out.println("Reading file: " + selectedFile.getAbsolutePath());
                try (BufferedReader reader = Files.newBufferedReader(file)) {
                    String rec;
                    while ((rec = reader.readLine()) != null) {
                        lineCount++;
                        System.out.printf("Line %4d %-60s%n", lineCount, rec);

                        String trimmed = rec.trim();
                        if (!trimmed.isEmpty()) {
                            String[] words = trimmed.split("\\s+");
                            wordCount += words.length;
                        }

                        charCount += rec.length();
                    }
                }

                System.out.println("\n\nData file read!");
                System.out.println("File: " + selectedFile.getAbsolutePath());
                System.out.println("Number of lines     : " + lineCount);
                System.out.println("Number of words     : " + wordCount);
                System.out.println("Number of characters: " + charCount);
            }
            else
            {
                System.out.println("No file selected!!! ... exiting.\nRun the program again and select a file.");
            }
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File not found!!!");
            e.printStackTrace();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}