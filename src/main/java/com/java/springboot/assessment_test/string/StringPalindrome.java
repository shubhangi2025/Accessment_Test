package com.java.springboot.assessment_test.string;

/**
 * This example checks if a string is a palindrome, ignoring case.
 * Convert string to lowercase, remove non-alphanumeric chars, and compare with its reverse.
 */
public class StringPalindrome {
    public static void main(String[] args){

        String s = "madam";
        System.out.println("Is madam palindrome string: " + isPalindrome(s));

        s = "butter";
        System.out.println("Is butter palindrome string: " + isPalindrome(s));
    }

    private static boolean isPalindrome(String s) {
        String c= s.replaceAll("A-Za-z0-9","").toLowerCase();
        int i=0, j=c.length()-1;
        while (i<j){
            if (c.charAt(i++)!= c.charAt(j--)) {
                return false;
            }
        }
        return true;
    }
}
