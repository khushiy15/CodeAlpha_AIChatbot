
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AIChatbot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" ");
        System.out.println("🤖 Welcome to CodeAlpha AI Chatbot! 🤖");
        System.out.println("Type 'exit' or 'bye' to stop the chat.");
        System.out.println(" ");

        while (true) {
            System.out.print("\nYou: ");
            String input = sc.nextLine().trim().toLowerCase();

            // Exit Condition
            if (input.equals("exit") || input.equals("bye")) {
                System.out.println("Chatbot: Goodbye! Have a great day ahead! 👋");
                break;
            }

            // Chatbot Responses
            if (input.contains("hello") || input.contains("hi") || input.contains("hey")) {
                System.out.println("Chatbot: Hello! I am your AI Assistant. How can I help you today? 😊");
            }
            else if (input.contains("how are you")) {
                System.out.println("Chatbot: I'm just a computer program, but I'm running perfectly! Thanks for asking. How are you?");
            }
            else if (input.contains("your name") || input.contains("who are you")) {
                System.out.println("Chatbot: I am the CodeAlpha AI Chatbot, built using Java! 🚀");
            }
            else if (input.contains("time") || input.contains("date")) {
                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
                System.out.println("Chatbot: The current date and time is: " + now.format(formatter));
            }
            else if (input.contains("help")) {
                System.out.println("Chatbot: I can talk to you, tell you the current time/date, or just keep you company. Try asking: 'What is your name?' or 'What is the time?'");
            }
            else {
                System.out.println("Chatbot: Interesting! Tell me more about it. Or ask me something else! 🤔");
            }
        }
        sc.close();
    }
}
