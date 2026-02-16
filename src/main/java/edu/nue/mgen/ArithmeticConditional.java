package edu.nue.mgen;

import java.util.Scanner;

public class ArithmeticConditional {
        public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        long startTime = System.currentTimeMillis();
        
        System.out.println("Enter any word:");
        
        String word = scanner.nextLine();
        
        long endTime = System.currentTimeMillis();
        
        double reactionTime = (endTime - startTime) / 1000.0;
        
        if (word.isEmpty()) {
            System.out.println("You entered an empty line. Please reenter");
        } else {
            int wordLength = word.length();
            
            String classification;
            if (wordLength <= 5) {
                classification = "short";
            } else if (wordLength <= 10) {
                classification = "medium";
            } else {
                classification = "long";
            }
            
            System.out.println("Your word is " + word);
            System.out.println("It is a " + classification + " word");
            System.out.println("The length of the word is " + wordLength);
            System.out.println("Your reaction time is " + reactionTime + " seconds");
        }
        
        scanner.close();
    }
}
