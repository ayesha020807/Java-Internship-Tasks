import java.util.Scanner;

public class AIChatbot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== AI CHATBOT =====");
        System.out.println("Hello! I am your chatbot.");
        System.out.println("Type 'bye' to exit.");

        while (true) {
            System.out.print("You: ");
            String input = sc.nextLine().toLowerCase();

            if (input.contains("hello") || input.contains("hi")) {
                System.out.println("Bot: Hello! How are you?");
            }
            else if (input.contains("how are you")) {
                System.out.println("Bot: I am fine. How can I help you?");
            }
            else if (input.contains("your name")) {
                System.out.println("Bot: I am a Java AI Chatbot.");
            }
            else if (input.contains("thank")) {
                System.out.println("Bot: You are welcome!");
            }
            else if (input.contains("bye")) {
                System.out.println("Bot: Goodbye! Have a nice day.");
                break;
            }
            else {
                System.out.println("Bot: Sorry, I don't understand.");
            }
        }

        sc.close();
    }
}