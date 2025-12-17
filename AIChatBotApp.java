import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class ChatBot {

    private Map<String, String> knowledgeBase;

    public ChatBot() {
        knowledgeBase = new HashMap<>();

        // Training the bot (FAQ responses)
        knowledgeBase.put("hello", "Hello! How can I help you?");
        knowledgeBase.put("hi", "Hi there! How can I assist you?");
        knowledgeBase.put("how are you", "I'm fine! Thank you for asking.");
        knowledgeBase.put("what is java", "Java is an object-oriented programming language.");
        knowledgeBase.put("what is ai", "Artificial Intelligence is the simulation of human intelligence in machines.");
        knowledgeBase.put("what is nlp", "NLP stands for Natural Language Processing.");
        knowledgeBase.put("bye", "Goodbye! Have a great day.");
    }

    // NLP logic (simple keyword-based matching)
    public String getResponse(String userInput) {
        userInput = userInput.toLowerCase();

        for (String key : knowledgeBase.keySet()) {
            if (userInput.contains(key)) {
                return knowledgeBase.get(key);
            }
        }
        return "Sorry, I don't understand that. Please ask something else.";
    }
}

public class AIChatBotApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ChatBot bot = new ChatBot();

        System.out.println("🤖 AI Chatbot Started (Type 'bye' to exit)");

        while (true) {
            System.out.print("You: ");
            String userInput = sc.nextLine();

            if (userInput.equalsIgnoreCase("bye")) {
                System.out.println("Bot: Goodbye! 👋");
                break;
            }

            String response = bot.getResponse(userInput);
            System.out.println("Bot: " + response);
        }

        sc.close();
    }
}