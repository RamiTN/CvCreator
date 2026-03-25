package service;

import model.CV;
import model.JobOffer;
import model.Profile;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

/**
 * AiService handles AI-related functionalities using external API calls (e.g., Google Gemini).
 */
public class AiService {

    private static final String GEMINI_API_URL = "https://api.generativeai.googleapis.com/v1/models/gemini-3-flash-preview:generateContent";
    private static final String API_KEY = "YOUR_API_KEY_HERE"; // Replace with your key

    /**
     * Generate AI text from a prompt using Gemini.
     *
     * @param prompt the input content to generate text for
     * @return generated text
     */
    public String generateText(String prompt) {
        try {
            String jsonPayload = "{ \"contents\": \"" + prompt.replace("\"", "\\\"") + "\" }";

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(GEMINI_API_URL + "?key=" + API_KEY))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Extract generated text from response JSON (simplified)
            // You may want to use a library like Gson or Jackson
            String body = response.body();
            int start = body.indexOf("\"text\":") + 8;
            int end = body.indexOf("\"", start);
            if (start > 7 && end > start) {
                return body.substring(start, end);
            }

        } catch (Exception e) {
            System.err.println("[AiService] Error generating text: " + e.getMessage());
        }

        return "Error: Could not generate text.";
    }

    // Example mock methods (still usable for testing)
    public List<String> generateCVSuggestions(Profile profile) {
        String prompt = "Give CV suggestions for: " + profile.getBio();
        String result = generateText(prompt);
        return List.of(result);  // wrap in a list for consistency
    }

    public List<JobOffer> recommendJobs(CV cv) {
        String prompt = "Recommend jobs based on CV for: " + cv.getTitle();
        String result = generateText(prompt);
        // For demo, return a dummy JobOffer with AI text as description
        return List.of(new JobOffer(0, "Recommended Job", result));
    }

}