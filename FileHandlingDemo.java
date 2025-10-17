import java.io.*;
import java.nio.file.*;

public class FileHandlingDemo {

    public static void main(String[] args) {
        try {
            // -------------------------------
            // 1. Create a File
            // -------------------------------
            File file = new File("example.txt");
            if (file.createNewFile()) {
                System.out.println(" File created: " + file.getName());
            } else {
                System.out.println(" File already exists.");
            }

            // -------------------------------
            // 2. Write Text to File (FileWriter)
            // -------------------------------
            FileWriter writer = new FileWriter("example.txt");
            writer.write("Hello, Java File Handling!\n");
            writer.write("This is the second line.\n");
            writer.close();
            System.out.println(" Text written using FileWriter.");
            // -------------------------------
            // 3. Append Text using BufferedWriter
            // -------------------------------
            BufferedWriter bw = new BufferedWriter(new FileWriter("example.txt", true));
            bw.write("This line is appended using BufferedWriter.\n");
            bw.close();
            System.out.println(" Appended text using BufferedWriter.");

            // -------------------------------
            // 4. Read File (BufferedReader - line by line)
            // -------------------------------
            System.out.println("\n Reading file content (BufferedReader):");
            BufferedReader br = new BufferedReader(new FileReader("example.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();

            // -------------------------------
            // 5. Writing Binary File (FileOutputStream)
            // -------------------------------
            FileOutputStream fos = new FileOutputStream("data.dat");
            fos.write(new byte[]{10, 20, 30, 40, 50});
            fos.close();
            System.out.println(" Binary data written to data.dat");

            // -------------------------------
            // 6. Reading Binary File (FileInputStream)
            // -------------------------------
            System.out.println("\n Reading binary file (data.dat):");
            FileInputStream fis = new FileInputStream("data.dat");
            int b;
            while ((b = fis.read()) != -1) {
                System.out.print(b + " ");
            }
            fis.close();
            System.out.println("\n Binary file read successfully.");

            // -------------------------------
            // 7. Modern NIO API (Java 7+)
            // -------------------------------
            Path path = Paths.get("nio_example.txt");

            // Write text to file
            Files.writeString(path, "Hello from NIO API!\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);

            // Read text
            String content = Files.readString(path);
            System.out.println("\n NIO File Content:");
            System.out.println(content);

            // -------------------------------
            // 8. Check if file exists
            // -------------------------------
            if (file.exists()) {
                System.out.println(" example.txt exists, size = " + file.length() + " bytes");
            }

            // -------------------------------
            // 9. Delete a file
            // -------------------------------
            File deleteFile = new File("deleteme.txt");
            deleteFile.createNewFile(); // create for demo
            if (deleteFile.delete()) {
                System.out.println(" deleteme.txt deleted successfully.");
            } else {
                System.out.println(" Could not delete deleteme.txt.");
            }

            // -------------------------------
            // 10. Using try-with-resources (Auto Close)
            // -------------------------------
            System.out.println("\n Reading with try-with-resources:");
            try (BufferedReader reader = new BufferedReader(new FileReader("example.txt"))) {
                String l;
                while ((l = reader.readLine()) != null) {
                    System.out.println(l);
                }
            } // Auto-close happens here

        } catch (IOException e) {
            System.out.println(" Error: " + e.getMessage());
        }
    }
}

// ✅ What This Program Covers:

// Create file → File.createNewFile()

// Write text → FileWriter

// Append text → BufferedWriter

// Read text → BufferedReader (line by line)

// Write binary data → FileOutputStream

// Read binary data → FileInputStream

// Modern NIO → Files.writeString(), Files.readString()

// Check file existence & size → File.exists(), File.length()

// Delete file → File.delete()

// Auto-close resources → try-with-resources