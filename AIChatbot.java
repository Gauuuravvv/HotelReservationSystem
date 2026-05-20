
import java.util.Scanner;

public class AIChatbot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String input;

        System.out.println("===== AI CHATBOT =====");
        System.out.println("Type 'bye' to exit");

        while (true) {

            System.out.print("\nYou: ");
            input = sc.nextLine().toLowerCase();

            if (input.equals("hello")) {

                System.out.println("Bot: Hello User");

            } else if (input.equals("how are you")) {

                System.out.println("Bot: I am Fine");

            } else if (input.equals("what is your name")) {

                System.out.println("Bot: I am Java AI Bot");

            } else if (input.equals("bye")) {

                System.out.println("Bot: Goodbye");
                break;

            } else {

                System.out.println(
                        "Bot: Sorry, I don't understand"
                );
            }
        }

        sc.close();
    }
}
