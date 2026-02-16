package edu.nue.mgen;

import java.util.Scanner;

/**
 * Hello world!
 *
 */

// This is my first java project 

/** This is my very first java code */
public class App {
    public static void main(String[] args) {
        System.out.println("It is my first Java program");
        String name = "Nidhi", secondName, thirdName = "Abbhi";
        int num = 15, secondNum, thirdNum = 4;
        long longNum = 15000000000L, secondLongNum, thirdLongNum = 4000000000L;
        double doubNum = 15.3456789d, secondDoubNum, thirdDoubNum = 15.3456789E5d;
        float floatNum = 5.34f, secondFloatNum, thirdFloatNum = 5.34e4f;
        char charLetter = 'N', secondCharLetter, thirdCharLetter = 'A';
        boolean bool = true, secondBool = false;

        /**
         * convert initialized variables of type "int" to "long"
         * convert initialized variables of type "long" to "int"
         **/

        System.out.println(name);
        System.out.println(num);
        System.out.println(longNum);
        System.out.println(doubNum);
        System.out.println(floatNum);
        System.out.println(charLetter);
        System.out.println(bool);

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        secondName = scanner.nextLine(); 

        System.out.print("Enter an integer: ");
        secondNum = scanner.nextInt(); 

        // Convert int to long 
        long convertedFromInt = thirdNum;
        System.out.println("thirdNum (int) " + thirdNum + " converted to long: " + convertedFromInt);

        // Convert long to int
        int convertedFromLong = (int) thirdLongNum;
        System.out.println("thirdLongNum (long) " + thirdLongNum + " converted to int: " + convertedFromLong);

        // Arithmetic Operations 
        System.out.println("Addition " + (longNum + thirdLongNum));
        System.out.println("Subtraction" + (longNum - thirdLongNum));
        System.out.println("Multiplication" + (longNum * thirdLongNum));
        System.out.println("Division:" + (longNum / thirdLongNum));

        System.out.println("Addition: " + (floatNum + thirdFloatNum));
        System.out.println("Subtraction: " + (floatNum - thirdFloatNum));
        System.out.println("Multiplication: " + (floatNum * thirdFloatNum));
        System.out.println("Division: " + (floatNum / thirdFloatNum));

        int tempNum = 10;
        System.out.println("Original tempNum: " + tempNum);
        tempNum += 5;
        System.out.println("add " + tempNum);
        tempNum -= 3;
        System.out.println("sub: " + tempNum);
        tempNum *= 2;
        System.out.println("multiplication" + tempNum);
        tempNum /= 4;
        System.out.println("division " + tempNum);
        tempNum %= 3;
        System.out.println("module" + tempNum);

        // Logical Operations
        System.out.println("AND" + (bool && secondBool));
        System.out.println("OR" + (bool || secondBool));
        System.out.println("NOT" + (!bool));
        System.out.println("XOR " + (bool ^ secondBool));
        System.out.println("> " + (num > thirdNum));
        System.out.println("<" + (num < thirdNum));
        System.out.println(" >= " + (num >= thirdNum));
        System.out.println("<=" + (num <= thirdNum));
        System.out.println("==" + (num == thirdNum));
        System.out.println("!=" + (num != thirdNum));

    }

}
