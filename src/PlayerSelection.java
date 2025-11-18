/*
    Josue Cikanga | 38452028

    September 19, 2025

    Description

        Building a football selection program that takes user input,
        processes the different tasks and display accordingly.
            Program Elements
              - Variables declaration and user input using scanner
              - Final values and casting
              - Incrementation & Decrementation
              - Condition check with If & Switch statements
              - Ternary operator
*/

import java.util.Scanner;

public class PlayerSelection {
    public static void main(String[] args) {

        // Variable definition
        String name;
        int age, jerseyNum;
        double height, weight;

        // Defining of definitive values
        final float poundIndex = 0.45359237F;
        final int meter = 100;

        // Taking user input using scanner - a java object
        Scanner userInput1 = new Scanner(System.in);
        System.out.println("Enter your name");
        name = userInput1.nextLine();

        Scanner userInput2 = new Scanner(System.in);
        System.out.println("Enter your age");
        age = userInput2.nextInt();

        Scanner userInput3 = new Scanner(System.in);
        System.out.println("Enter your height in meter");
        height = userInput3.nextDouble();
        // Casting weight value from double into int data type
        // Multiplying that value with a definitive value declared early
        int heightCm = (int) (height*meter);

        Scanner userInput4 = new Scanner(System.in);
        System.out.println("Enter your weight in pounds");
        weight = userInput4.nextDouble();
        // Casting weight value from double into int data type
        // Multiplying that value with a definitive value declared early
        int weightKg = (int) (weight*poundIndex);

        Scanner userInput5 = new Scanner(System.in);
        System.out.println("Enter your jersey number");
        jerseyNum = userInput5.nextInt();

        // Age incrementation ++
        age ++;
        // Penalty simulation/decrementation--
        jerseyNum --;

        // Checking eligibility
        boolean isEligible = true;
        String checkEligibility = "";
        if (age >= 18 && age < 35) {
            if (weightKg < 90) {
                checkEligibility = "Eligible";
            } else {
                isEligible = false;
                checkEligibility = "Not Eligible";
            }
        }

        // Category check
        String category = "";
        if (age < 20) {
            category = "Rising Star";
        } else if (age < 30) {
            category = "Prime Player";
        } else {
            category = "Veteran";
        }

        // Switch based on entered jersey number
        String position = switch (jerseyNum) {
            case 1 -> "Goalkeeper";
            case 2, 5 -> "Defender";
            case 6, 8 -> "Midfielder";
            case 7, 11 -> "Winger";
            case 9 -> "Striker";
            case 10 -> "Playmaker";
            default -> "Player position is not known";
        };

        // Check the status of the attacker jersey
        String attJersey = (jerseyNum >= 8 && jerseyNum <= 11) ? "Yes" : "No";

        // Check the lineup
        String decision = "";
        if (category == "Prime Player") {
            if (weightKg < 80) {
                decision = "Lineup";
            } else {
                decision = "Bench";
            }
        }

        // Check of the player state
        String state = (isEligible && decision != "Bench") ? "Play" : "Rest";

        // Program Final Output
        System.out.println("Player Name - " + name);
        System.out.println("Age - " + age + " yo" + " Category: " + category);
        System.out.println("Incremented Height (++) - " + heightCm + "cm");
        System.out.println("Weight - " + weightKg + "kg");
        System.out.println("Decremented Jersey Number (--) - " + jerseyNum);
        System.out.println("Player Position - " + position);
        System.out.println("Eligibility check - " + checkEligibility);
        System.out.println("Attacker jersey - " + attJersey);
        System.out.println("Lineup Decision - " + decision);
        System.out.println("Final Decision - " + state);

        // Loops for ...
//        for (int i = 0; i < 10; i++) {
//            System.out.println("Player Name - " + name);
//        }
    }
}