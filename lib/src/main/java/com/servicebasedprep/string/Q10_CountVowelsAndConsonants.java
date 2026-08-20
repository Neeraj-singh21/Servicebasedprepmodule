package com.servicebasedprep.string;

/**
 * Question 10: Count vowels and consonants in a string.
 * 
 * Company Tags: TCS Ninja Walk-in, Infosys, Internshala, W3Schools
 * Frequency: 6+ times across interview sheets
 * 
 * @author Neeraj Singh
 */
public class Q10_CountVowelsAndConsonants {

    public static class VowelConsonantCount {
        public final int vowels;
        public final int consonants;
        public final int specialAndDigits;

        public VowelConsonantCount(int vowels, int consonants, int specialAndDigits) {
            this.vowels = vowels;
            this.consonants = consonants;
            this.specialAndDigits = specialAndDigits;
        }

        @Override
        public String toString() {
            return String.format("Vowels: %d, Consonants: %d, Others (Spaces/Digits/Special): %d",
                    vowels, consonants, specialAndDigits);
        }
    }

    /**
     * APPROACH 1: Single-Pass ASCII Checking (Optimal O(n) Time, O(1) Space)
     */
    public static VowelConsonantCount countVowelsConsonantsManual(String str) {
        if (str == null || str.isEmpty()) {
            return new VowelConsonantCount(0, 0, 0);
        }

        int vowels = 0;
        int consonants = 0;
        int others = 0;

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            // Convert to lowercase if uppercase
            if (c >= 'A' && c <= 'Z') {
                c = (char) (c + 32);
            }

            if (c >= 'a' && c <= 'z') {
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            } else {
                others++;
            }
        }

        return new VowelConsonantCount(vowels, consonants, others);
    }

    /**
     * APPROACH 2: Using Java 8 Streams
     */
    public static VowelConsonantCount countWithStreams(String str) {
        if (str == null || str.isEmpty()) return new VowelConsonantCount(0, 0, 0);

        String lower = str.toLowerCase();
        long vowels = lower.chars()
                .filter(c -> "aeiou".indexOf(c) != -1)
                .count();

        long consonants = lower.chars()
                .filter(c -> c >= 'a' && c <= 'z' && "aeiou".indexOf(c) == -1)
                .count();

        long others = str.length() - (vowels + consonants);

        return new VowelConsonantCount((int) vowels, (int) consonants, (int) others);
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" Q10: Count Vowels & Consonants | Author: Neeraj Singh");
        System.out.println("=========================================================================");

        String[] testStrings = {
            "Hello World 2026!",
            "Service Based Prep",
            "AEIOUaeiou",
            "bcdfg"
        };

        for (String test : testStrings) {
            System.out.println("Input: \"" + test + "\"");
            System.out.println("  [Approach 1 - Manual ASCII]: " + countVowelsConsonantsManual(test));
            System.out.println("  [Approach 2 - Streams]:      " + countWithStreams(test));
            System.out.println();
        }
    }
}
