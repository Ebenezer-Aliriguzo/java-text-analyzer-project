package textanalyzer;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

/**
 * A comprehensive, robust text analysis tool designed to perform 
 * word and character computations on a given paragraph or lengthy text.
 * Built for CS 1103 Programming 2 assignment.
 */
public class TextAnalysisTool {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String inputText = "";

        System.out.println("==================================================");
        System.out.println("        WELCOME TO THE TEXT ANALYSIS TOOL         ");
        System.out.println("==================================================");

        // 1. User Input & Strict Validation Loop
        while (true) {
            System.out.println("\nPlease enter a paragraph or a lengthy text below:");
            if (scanner.hasNextLine()) {
                inputText = scanner.nextLine().trim();
            }

            if (inputText.isEmpty()) {
                System.out.println("[ERROR] Input cannot be empty. Please provide valid text.");
            } else {
                break;
            }
        }

        System.out.println("\n--- Processing Text Data ---");

        // 2. Character Count (Including spaces and punctuation)
        int totalCharacters = inputText.length();
        System.out.println("Total Character Count: " + totalCharacters);

        // 3. Word Count & Tokenization
        // Splitting by one or more consecutive white spaces
        String[] words = inputText.split("\\s+");
        int totalWords = words.length;
        System.out.println("Total Word Count: " + totalWords);

        // 4. Most Common Character Computation
        char mostCommonChar = ' ';
        int maxCharCount = 0;
        Map<Character, Integer> charFrequencyMap = new HashMap<>();

        for (int i = 0; i < inputText.length(); i++) {
            char currentChar = inputText.charAt(i);
            // Skipping space characters to evaluate meaningful textual data
            if (currentChar == ' ') {
                continue;
            }
            charFrequencyMap.put(currentChar, charFrequencyMap.getOrDefault(currentChar, 0) + 1);
            
            if (charFrequencyMap.get(currentChar) > maxCharCount) {
                maxCharCount = charFrequencyMap.get(currentChar);
                mostCommonChar = currentChar;
            }
        }
        
        if (maxCharCount > 0) {
            System.out.println("Most Common Character: '" + mostCommonChar + "' (Occurrences: " + maxCharCount + ")");
        } else {
            System.out.println("Most Common Character: None found (Text consists only of spaces).");
        }

        // 5. Unique Words Computation (Case-insensitive)
        Set<String> uniqueWordsSet = new HashSet<>();
        for (String word : words) {
            // Clean up basic trailing punctuation marks for accurate word evaluation
            String cleanWord = word.replaceAll("[^a-zA-Z0-String0-9]", "").toLowerCase();
            if (!cleanWord.isEmpty()) {
                uniqueWordsSet.add(cleanWord);
            }
        }
        System.out.println("Number of Unique Words (Case-Insensitive): " + uniqueWordsSet.size());

        System.out.println("\n==================================================");
        System.out.println("            INTERACTIVE QUERY ENGINE              ");
        System.out.println("==================================================");

        // 6. Case-Insensitive Character Frequency Query
        System.out.print("\nEnter a specific character to search for its frequency: ");
        String charInput = scanner.nextLine();
        
        // Validation for single character input
        while (charInput == null || charInput.length() != 1) {
            System.out.print("[ERROR] Invalid entry. Please enter exactly ONE character: ");
            charInput = scanner.nextLine();
        }
        
        char targetChar = Character.toLowerCase(charInput.charAt(0));
        int targetCharCount = 0;
        for (int i = 0; i < inputText.length(); i++) {
            if (Character.toLowerCase(inputText.charAt(i)) == targetChar) {
                targetCharCount++;
            }
        }
        System.out.println("The character '" + charInput.charAt(0) + "' occurs " + targetCharCount + " time(s) (Case-Insensitive).");

        // 7. Case-Insensitive Word Frequency Query
        System.out.print("\nEnter a specific word to search for its frequency: ");
        String targetWord = scanner.nextLine().trim();
        
        // Validation for word input
        while (targetWord.isEmpty() || targetWord.contains(" ")) {
            System.out.print("[ERROR] Invalid entry. Please enter a single word with no spaces: ");
            targetWord = scanner.nextLine().trim();
        }

        int targetWordCount = 0;
        String normalizedTarget = targetWord.toLowerCase();
        for (String word : words) {
            String cleanWord = word.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
            if (cleanWord.equals(normalizedTarget)) {
                targetWordCount++;
            }
        }
        System.out.println("The word \"" + targetWord + "\" occurs " + targetWordCount + " time(s) (Case-Insensitive).");

        System.out.println("\n==================================================");
        System.out.println("        ANALYSIS COMPLETE. THANK YOU!             ");
        System.out.println("==================================================");
        
        scanner.close();
    }
}