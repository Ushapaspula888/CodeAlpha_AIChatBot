import java.util.Scanner;

public class AIChatBot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("********************************");
        System.out.println("      AI CHATBOT");
        System.out.println("********************************");

        System.out.print("Hi! What is your name? ");
        String name = sc.nextLine();

        System.out.println("Hello, " + name + "! Nice to meet you.");
        System.out.println();

        System.out.println("You can ask me these questions:");
        System.out.println("1. Hello");
        System.out.println("2. How are you?");
        System.out.println("3. What is Java?");
        System.out.println("4. Who created Java?");
        System.out.println("5. Bye");

        System.out.print("\nAsk your question: ");
        String question = sc.nextLine();

        if (question.equalsIgnoreCase("Hello")) {
            System.out.println("ChatBot: Hello! Have a great day!");
        }
        else if (question.equalsIgnoreCase("How are you?")) {
            System.out.println("ChatBot: I am doing great. Thanks for asking!");
        }
        else if (question.equalsIgnoreCase("What is Java?")) {
            System.out.println("ChatBot: Java is a popular programming language.");
        }
        else if (question.equalsIgnoreCase("Who created Java?")) {
            System.out.println("ChatBot: Java was created by James Gosling.");
        }
        else if (question.equalsIgnoreCase("Bye")) {
            System.out.println("ChatBot: Goodbye! Have a nice day.");
        }
        else {
            System.out.println("ChatBot: Sorry, I don't understand that question.");
        }

        sc.close();
    }
}