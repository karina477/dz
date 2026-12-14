package org.example;

public class StringUtils {

    public boolean isPalindrome(String input){
        if(input == null){
            return false;
        }

        String normalized = input.toLowerCase();
        String reversed = new StringBuilder(normalized).reverse().toString();

        return normalized.equals(reversed);
    }

    public int countVowels(String input){
        if (input == null){
            return 0;
        }
        long vowelCount = input.chars()
                .mapToObj(c -> (char) c)
                .filter(c -> isVowel(c))
                .count();
        return (int)vowelCount;
    }

    private boolean isVowel(char c) {
        return "aeiouAEIOU".indexOf(c) != -1;
    }
}
