import java.util.Map;

public class ChatBot {
    private FAQ faq;

    public ChatBot() {
        faq = new FAQ();
    }

    public String getResponse(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "Please type something so I can assist you.";
        }

        // 1. Convert input to lowercase
        String normalizedInput = input.toLowerCase();

        // 2. Remove punctuation
        // This regex removes any character that is not a letter, number, or whitespace
        normalizedInput = normalizedInput.replaceAll("[^a-z0-9\\s]", "");

        // 3. Split text into words
        String[] words = normalizedInput.split("\\s+");

        // 4. Match keywords and return the best matching response
        String bestResponse = null;
        int maxMatches = 0;

        for (Map.Entry<String[], String> entry : faq.getKnowledgeBase().entrySet()) {
            String[] keywords = entry.getKey();
            int currentMatches = 0;

            for (String word : words) {
                for (String keyword : keywords) {
                    if (word.equals(keyword)) {
                        currentMatches++;
                    }
                }
            }

            if (currentMatches > maxMatches) {
                maxMatches = currentMatches;
                bestResponse = entry.getValue();
            }
        }

        if (bestResponse != null && maxMatches > 0) {
            return bestResponse;
        }

        // Default response if no match is found
        return "Sorry, I don't understand. Please ask about admissions, fees, courses, or placements.";
    }
}
