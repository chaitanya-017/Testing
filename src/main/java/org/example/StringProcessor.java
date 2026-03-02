package org.example;

public class StringProcessor {

    // Concatenate two strings
    public String concatenate(String a, String b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Strings cannot be null");
        }
        return a + b;
    }

    // Check if string is palindrome
    public boolean isPalindrome(String str) {
        if (str == null) {
            return false; // Null is not considered palindrome
        }

        String reversed = new StringBuilder(str).reverse().toString();
        return str.equals(reversed);
    }
}