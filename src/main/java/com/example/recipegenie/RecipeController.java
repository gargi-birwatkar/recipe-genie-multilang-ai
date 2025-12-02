package com.example.recipegenie;

// Correct imports for the official google-genai library v1.0.0
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

// Spring Framework imports
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class RecipeController {

    private final Client client;

    public RecipeController() {
        // The SDK will automatically and securely find the GOOGLE_API_KEY environment variable.
        this.client = new Client();
    }

    @PostMapping("/generate")
    public ResponseEntity<Map<String, String>> generateRecipe(@RequestBody RecipeRequest request) {
        try {
            String prompt = buildPrompt(request);
            if (prompt == null) {
                return ResponseEntity.badRequest().body(Map.of("error", "Invalid request type. Must be 'search' or 'ingredient'."));
            }

            // Generate content using the clean, official method
            GenerateContentResponse response = client.models.generateContent("gemini-2.5-flash", prompt, null);

            // Directly use the text from the response
            String recipeText = response.text().trim();

            // The frontend expects a JSON object with a "recipe" key
            Map<String, String> result = Map.of("recipe", recipeText);

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "API Error: " + e.getMessage()));
        }
    }

    /**
     * Builds a highly specific prompt to control the AI's output format.
     */
    private String buildPrompt(RecipeRequest request) {
        // This is a very strict set of instructions for the AI.
        String formattingRules =
                "You are a recipe generator. Your ONLY output is plain text. " +
                "DO NOT use Markdown, bolding, or special characters like '#', '*', or '---'. " +
                "DO NOT output the literal characters '\\' followed by 'n'. " +
                "To create a new line, use an actual line break. " +
                "Every single ingredient, instruction step, and tip MUST be on its own separate new line. " +
                "Use a single blank line to separate sections.\n\n" +
                "Follow this exact structure:\n" +
                "Title: [Creative or dish name]\n\n" +
                "Description: [A single, short sentence overview]\n\n" +
                "Prep Time: [X min] | Cook Time: [X min] | Servings: [X]\n\n" +
                "Ingredients:\n" +
                "- [Item 1]\n" +
                "- [Item 2]\n" +
                "...\n\n" +
                "Instructions:\n" +
                "1. [Step 1 on its own line]\n" +
                "2. [Step 2 on its own line]\n" +
                "...\n\n" +
                "Tips:\n" +
                "1. [Tip 1 on its own line]\n" +
                "2. [Tip 2 on its own line]\n";

        // NEW: Instruction for the AI to use the selected language
        String languageInstruction = String.format("Generate the entire recipe, including the Title, Description, and all text, entirely in %s.", request.getLanguage());

        if ("ingredient".equalsIgnoreCase(request.getType())) {
            return String.format(
                    "%s\n\nCreate a recipe based on these details.\n\n" + // <-- Language instruction first
                    "Available Ingredients: %s\n" +
                    "Difficulty Level: %s (Gordon Ramsay: advanced; Sanjeev Kapoor: authentic home-style; Uncle Roger: easy & simple).\n" +
                    "Preferences: %s\n" +
                    "Allergies: %s\n" +
                    "Diets: %s\n\n" +
                    "%s", // Formatting rules
                    languageInstruction, // Pass the new instruction
                    request.getIngredients(),
                    request.getDifficulty(),
                    request.getPreferences() != null && !request.getPreferences().isEmpty() ? request.getPreferences() : "None",
                    request.getAllergies() != null && !request.getAllergies().isEmpty() ? request.getAllergies() : "None",
                    request.getDiets() != null && !request.getDiets().isEmpty() ? String.join(", ", request.getDiets()) : "None",
                    formattingRules
            );
        }
        else if ("search".equalsIgnoreCase(request.getType())) {
            return String.format(
                    "%s\n\nCreate a recipe for \"%s\".\n\n%s", // <-- Language instruction first
                    languageInstruction, // Pass the new instruction
                    request.getQuery(),
                    formattingRules
            );
        }
        return null;
    }
}