import java.util.Scanner;

public class SimpleChatBot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello! I am ChatBot. Type 'bye' to exit.");

        while (true) {
            System.out.print("You: ");
            String input = sc.nextLine().trim().toLowerCase();

            if (input.isEmpty()) {
                continue;
            }

            if (input.contains("hello")) {
                System.out.println("Bot: Hi! How are you?");
            } else if (input.contains("how are you")) {
                System.out.println("Bot: I'm just a program, but I'm good!");
            } else if (input.equals("bye")) {
                System.out.println("Bot: Goodbye!");
                break;
            } else if(input.contains("open google")){
                System.out.println("Bot: Opening Google...");
                try {
                    java.awt.Desktop.getDesktop().browse(java.net.URI.create("http://www.google.com"));
                } catch (Exception e) {
                    System.out.println("Bot: Unable to open browser.");
                }
            
            }
            else if (input.contains("open youtube")){
                System.out.println("Bot: Opening YouTube...");
                try {
                    java.awt.Desktop.getDesktop().browse(java.net.URI.create("http://www.youtube.com"));
                } catch (Exception e) {
                    System.out.println("Bot: Unable to open browser.");
                }
            }
             else if (input.contains("what is your name")) {
                System.out.println("Bot: I am ChatBot.");
            }
            else if (input.contains("open vs code with javaprogram folder")){
                System.out.println("Bot: Opening VS Code with JavaProgram folder...");
                try {
                    new ProcessBuilder("code", "C:\\Path\\To\\Your\\JavaProgram").start();
                } catch (Exception e) {
                    System.out.println("Bot: Unable to open VS Code.");
                }
            }
            else if (input.contains("open intellij with java project folder")){
                System.out.println("Bot: Opening IntelliJ with JavaProject folder...");
                try {
                    new ProcessBuilder("C:\\Path\\To\\IntelliJ\\bin\\idea64.exe", "C:\\Path\\To\\Your\\JavaProject").start();
                } catch (Exception e) {
                    System.out.println("Bot: Unable to open IntelliJ.");
                }
            }
            else if (input.contains("open eclipse with java project folder")){
                System.out.println("Bot: Opening Eclipse with JavaProject folder...");
                try {
                    new ProcessBuilder("C:\\Path\\To\\Eclipse\\eclipse.exe", "-data", "C:\\Path\\To\\Your\\JavaProject").start();
                } catch (Exception e) {
                    System.out.println("Bot: Unable to open Eclipse.");
                }
            }
            else if (input.contains("open notepad")){
                System.out.println("Bot: Opening Notepad...");
                try {
                    new ProcessBuilder("notepad.exe").start();
                } catch (Exception e) {
                    System.out.println("Bot: Unable to open Notepad.");
                }
            }
            else if (input.contains("open command prompt")){
                System.out.println("Bot: Opening Command Prompt...");
                try {
                    new ProcessBuilder("cmd.exe").start();
                } catch (Exception e) {
                    System.out.println("Bot: Unable to open Command Prompt.");
                }
            }
            else if (input.contains("open calculator")){
                System.out.println("Bot: Opening Calculator...");
                try {
                    new ProcessBuilder("calc.exe").start();
                } catch (Exception e) {
                    System.out.println("Bot: Unable to open Calculator.");
                }
            }
            else {
                System.out.println("Bot: Sorry, I don't understand.");
            }
            
        }
        sc.close();
    }
}
