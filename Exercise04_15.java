//James Tronson
//Lab 1 Sep 30th 2025
package Lab1;

import java.util.Scanner;

public class Exercise04_15 {
    public static void main(String[] args) {
        // used string builder instead of string to be able to append and not make new
        // string everytime
        System.out.print("Enter a number as a string:  ");
        Exercise04_15 ob = new Exercise04_15();
        StringBuilder newNumber = new StringBuilder();
        Scanner input = new Scanner(System.in);
        String s = input.nextLine();

        // Loop thru the string and check if char or number.
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(s.charAt(i))) {
                // System.out.println(ch + "is a digit so just print it");
                newNumber.append(s.charAt(i));
            } else if (Character.isLetter(s.charAt(i))) {
                // if its a char than run the getNumber method
                newNumber.append(ob.getNumber(s.charAt(i)));
            } else {
                //other characters just print it
                newNumber.append(s.charAt(i));
            }

        }
        // print the converted number
        System.out.println(newNumber);

    }

    // get number method to convert char into number
    public int getNumber(char upperCaseLetter) {
        int number = 0;
        switch (Character.toUpperCase(upperCaseLetter)) {
            case 'A':
                number = 2;
                break;
            case 'B':
                number = 2;
                break;
            case 'C':
                number = 2;
                break;
            case 'D':
                number = 3;
                break;
            case 'E':
                number = 3;
                break;
            case 'F':
                number = 3;
                break;
            case 'G':
                number = 4;
                break;
            case 'H':
                number = 4;
                break;
            case 'I':
                number = 4;
                break;
            case 'J':
                number = 5;
                break;
            case 'K':
                number = 5;
                break;
            case 'L':
                number = 5;
                break;
            case 'M':
                number = 6;
                break;
            case 'N':
                number = 6;
                break;
            case 'O':
                number = 6;
                break;
            case 'P':
                number = 7;
                break;
            case 'Q':
                number = 7;
                break;
            case 'R':
                number = 7;
                break;
            case 'S':
                number = 7;
                break;
            case 'T':
                number = 8;
                break;
            case 'U':
                number = 8;
                break;
            case 'V':
                number = 8;
                break;
            case 'W':
                number = 9;
                break;
            case 'X':
                number = 9;
                break;
            case 'Y':
                number = 9;
                break;
            case 'Z':
                number = 9;
                break;

        }
        // return the converted cahr
        return number;
    }
}