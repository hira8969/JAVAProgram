import java.io.*;
import java.util.*;
public class FileHandler {
    public static void textFileOperations() {
        String filename = "example.txt";
        try {
            
            FileWriter writer = new FileWriter(filename);
            writer.write("Hello, this is a text file.\n");
            writer.write("We are learning File Handling in Java.\n");
            writer.close();
            FileWriter appendWriter = new FileWriter(filename, true);
            appendWriter.write("This line is appended.\n");
            appendWriter.close();
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            System.out.println("---- Reading Text File ----");
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();

        } catch (IOException e) {
            System.out.println("Error in text file operations.");
            e.printStackTrace();
        }
    }
    public static void csvFileOperations() {
        String filename = "example.txt";

        try {
            FileWriter writer = new FileWriter(filename);
            writer.write("Name,Age,City\n");
            writer.write("Hira,18,Patna\n");
            writer.write("Ravi,25,Delhi\n");
            writer.write("Aman,28,Mumbai\n");
            writer.close();
            FileWriter appendWriter = new FileWriter(filename, true);
            appendWriter.write("Sneha,21,Nepal\n");
            appendWriter.close();
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            System.out.println("---- Reading text File ----");
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println(Arrays.toString(data));
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error in text file operations.");
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        textFileOperations();   
        csvFileOperations();    
        System.out.println();
    }
}

