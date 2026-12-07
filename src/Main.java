import java.util.Scanner;
import java.util.Map;
import java.util.LinkedHashMap;

public class Main {
    public static String reverseSentence(String sentence) {
        return new StringBuilder(sentence).reverse().toString();
    }
    public static boolean isPalindrome(String word) {
        String cleanedWord = word.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String reversed = new StringBuilder(cleanedWord).reverse().toString();
        return !cleanedWord.isEmpty() && cleanedWord.equals(reversed);
    }
    public static int countVowels(String sentence) {
        int count = 0;
        for (int i = 0; i < sentence.length(); i++) {
            char ch = Character.toLowerCase(sentence.charAt(i));
            if ("aeiou".indexOf(ch) != -1) {
                count++;
            }
        }
        return count;
    }
    public static String findLongestWord(String sentence) {
        String longestWord = "";
        for (String word : sentence.trim().split("\\s+")) {
            String cleanedWord = word.replaceAll("^[^a-zA-Z0-9]+|[^a-zA-Z0-9]+$", "");
            if (cleanedWord.length() > longestWord.length()) {
                longestWord = cleanedWord;
            }
        }
        return longestWord;
    }
    public static int countWords(String sentence) {
        if (sentence.trim().isEmpty()) {
            return 0;
        }
        return sentence.trim().split("\\s+").length;
    }
    public static int countCharacters(String sentence) {
        return sentence.replaceAll("\\s", "").length();
    }
    public static int countWordFrequency(String sentence, String target) {
        if (target.trim().isEmpty()) {
            return 0;
        }
        String searchWord = target.replaceAll("^[^a-zA-Z0-9]+|[^a-zA-Z0-9]+$", "").toLowerCase();
        if (searchWord.isEmpty()) {
            return 0;
        }
        int count = 0;
        for (String word : sentence.split("\\s+")) {
            String cleanedWord = word.replaceAll("^[^a-zA-Z0-9]+|[^a-zA-Z0-9]+$", "").toLowerCase();
            if (cleanedWord.equals(searchWord)) {
                count++;
            }
        }
        return count;
    }
    public static void displayFullAnalysis(String sentence) {
        System.out.println("\n__________ FULL TEXT ANALYSIS __________");
        System.out.println("\nOriginal Sentence: " + sentence);
        System.out.println("\nReversed Sentence: " + reverseSentence(sentence));
        System.out.println("\nPalindrome Words:");
        boolean foundPalindrome = false;
        for (String word : sentence.split("\\s+")) {
            String cleanedWord = word.replaceAll("^[^a-zA-Z0-9]+|[^a-zA-Z0-9]+$", "");
            if (isPalindrome(cleanedWord)) {
                System.out.println("Yes! " + cleanedWord + " is a palindrome.");
                foundPalindrome = true;
            }
        }
        if (!foundPalindrome) {
            System.out.println("No palindrome words found.");
        }
        System.out.println("\nTotal Vowels: " + countVowels(sentence));
        System.out.println("Longest Word: " + findLongestWord(sentence));
        System.out.println("Total Words: " + countWords(sentence));
        System.out.println("Total Characters (excluding spaces): " + countCharacters(sentence));
        System.out.println("\nWord Frequency:");
        Map<String, Integer> frequency = new LinkedHashMap<>();
        for (String word : sentence.split("\\s+")) {
            String cleanedWord = word.replaceAll("^[^a-zA-Z0-9]+|[^a-zA-Z0-9]+$", "").toLowerCase();
            if (!cleanedWord.isEmpty()) {
                frequency.put(cleanedWord, frequency.getOrDefault(cleanedWord, 0) + 1);
            }
        }
        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
            System.out.println(entry.getKey() + " : "
                    + entry.getValue());
        }
        System.out.println("\n________________________________________");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("___________________________");
        System.out.println("| WELCOME TO TEXT TOOLKIT |");
        System.out.println("___________________________");
        System.out.print("\nEnter a sentence: ");
        String sentence = scanner.nextLine();
        while (true) {
            System.out.println("\n______________ MENU ______________");
            System.out.println("1. Display Full Text Analysis");
            System.out.println("2. Check Palindrome");
            System.out.println("3. Count Vowels");
            System.out.println("4. Reverse Sentence");
            System.out.println("5. Find Longest Word");
            System.out.println("6. Count Words");
            System.out.println("7. Count Characters");
            System.out.println("8. Find Word Frequency");
            System.out.println("9. Enter a New Sentence");
            System.out.println("0. Exit");
            System.out.println("__________________________________");
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    displayFullAnalysis(sentence);
                    break;
                case "2":
                    System.out.println("\n_________ PALINDROME CHECK _________");
                    System.out.println("Checking sentence: " + sentence);
                    boolean foundPalindrome = false;
                    for (String word : sentence.split("\\s+")) {
                        String cleanedWord = word.replaceAll("^[^a-zA-Z0-9]+|[^a-zA-Z0-9]+$", "");
                        if (isPalindrome(cleanedWord)) {
                            System.out.println("Palindrome found: " + cleanedWord);
                            foundPalindrome = true;
                        }
                    }
                    if (foundPalindrome) {
                        System.out.println("Result: The sentence contains palindrome word(s).");
                    } else {
                        System.out.println("No palindrome words found.");
                        System.out.println("Result: The sentence does not contain any palindrome words.");
                    }
                    System.out.println("______________________________________");
                    break;
                case "3":
                    System.out.println("Total vowels: " + countVowels(sentence));
                    break;
                case "4":
                    System.out.println("Reversed sentence: " + reverseSentence(sentence));
                    break;
                case "5":
                    System.out.println("Longest word: " + findLongestWord(sentence));
                    break;
                case "6":
                    System.out.println("Total words: " + countWords(sentence));
                    break;
                case "7":
                    System.out.println("Total characters (excluding spaces): " + countCharacters(sentence));
                    break;
                case "8":
                    System.out.print("Enter the word to search: ");
                    String target = scanner.nextLine();
                    System.out.println("'" + target + "' appears " + countWordFrequency(sentence, target) + " time(s).");
                    break;
                case "9":
                    System.out.print("Enter a new sentence: ");
                    sentence = scanner.nextLine();
                    System.out.println("Sentence updated successfully!");
                    break;
                case "0":
                    System.out.println("\nThank you for using Text Toolkit!");
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}