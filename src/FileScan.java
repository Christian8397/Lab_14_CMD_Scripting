import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.StringTokenizer;

public class FileScan {

    public static void main(String[] args) {
        File fileToScan = null;

        if (args != null && args.length == 1 && args[0] != null && !args[0].isEmpty()) {
            File f = new File(args[0]);
            if (!f.exists()) {
                f = new File("src", args[0]);
            }
            if (!f.exists()) {
                System.err.println("Error: File not found: " + args[0]);
                return;
            }
            fileToScan = f;
        } else {
            final File[] chosen = new File[1];
            try {
                if (EventQueue.isDispatchThread()) {
                    chosen[0] = showChooser();
                } else {
                    SwingUtilities.invokeAndWait(() -> {
                        chosen[0] = showChooser();
                    });
                }
            } catch (Exception e) {
                System.err.println("Error launching file chooser: " + e.getMessage());
                return;
            }

            if (chosen[0] == null) {
                System.out.println("No file selected. Exiting.");
                return;
            }
            fileToScan = chosen[0];
        }

        scanFile(fileToScan);
    }

    private static File showChooser() {
        JFileChooser chooser = new JFileChooser(new File("src"));
        chooser.setDialogTitle("Select file to scan");
        int result = chooser.showOpenDialog(null);
        if (result == JFileChooser.APPROVE_OPTION) {
            return chooser.getSelectedFile();
        }
        return null;
    }

    public static void scanFile(File file) {
        System.out.println("Scanning file: " + file.getAbsolutePath());
        int lines = 0;
        long words = 0;
        long chars = 0;
        final int previewLines = 10;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int previewCount = 0;
            while ((line = br.readLine()) != null) {
                lines++;
                chars += line.length() + 1;
                StringTokenizer st = new StringTokenizer(line);
                words += st.countTokens();

                if (previewCount < previewLines) {
                    System.out.println(line);
                    previewCount++;
                }
            }
            System.out.println("Lines: " + lines);
            System.out.println("Words: " + words);
            System.out.println("Characters: " + chars);
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}