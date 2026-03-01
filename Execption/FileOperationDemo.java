import java.io.*;
public class FileOperationDemo {

    public static void writeFile(String filename, String data) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(data);
            System.out.println(" Data written to file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static void readFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            System.out.println(" File Content:");
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println(" Error reading file.");
            e.printStackTrace();
        }
    }
    public static void updateFile(String filename, String newData) {
        try (FileWriter writer = new FileWriter(filename, false)) { // overwrite
            writer.write(newData);
            System.out.println(" File updated successfully.");
        } catch (IOException e) {
            System.out.println(" Error updating file.");
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        try {
            File f = new File("demo.txt");
            System.out.println("To Check the File exist or not: " + f.exists());
            if (f.createNewFile()) {
                System.out.println("File created: " + f.getName());
            } else {
                System.out.println("File already exists.");
            }
            System.out.println("File exists after check: " + f.exists());
            writeFile(f.getName(), "Hello, this is the first content of the file.\n");
            readFile(f.getName());
            updateFile(f.getName(), "This is the UPDATED content of the file.\n");
            readFile(f.getName());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
