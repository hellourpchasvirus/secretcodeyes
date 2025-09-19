package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] results = {};
        for (int a = 0; a < 1; a++) {//This is a for loop, for playing the game again
            int randomNumber = (int) (Math.random() * 101);//Here we are generating a random number from 1 to 100.
            //System.out.println(randomNumber);
            boolean userCorrect = false;
            boolean botCorrect = false;
            int botMin = 1;
            int botMax = 100;
            for (int i = 0; i < 5; i++) {//A for loop, set to run 5 times.
                System.out.println("Guess a number(1-100):");
                int guessedNumber;
                try {//Here, we use a try and catch block to ensure the input is an integer.
                    guessedNumber = sc.nextInt();
                } catch (Exception e) {
                    System.out.println("Not an integer.\n" + e);
                    sc.next();
                    i--;//Here we decrement i so the user gets another chance because they entered the wrong type of input.
                    System.out.println(5 - i - 1 + " guesses remain.");
                    continue;//We continue on this line, so we can try the for loop again.
                }
                if (guessedNumber == randomNumber) {//If the guessed number is correct, it will break from the loop.
                    System.out.println("Correct!");
                    userCorrect = true;
                    break;
                } else if (guessedNumber > 100 || guessedNumber < 1) {//This will run if the guessed number is out of bounds.
                    System.out.println("Not a number between 1 and 100.");
                    i--;//We continue on this line, so we can try the for loop again.
                } else {//Otherwise, it is wrong.
                    System.out.println("Wrong!");
                    if (guessedNumber < randomNumber) {//This will run if the correct number is larger than the guessed number.
                        System.out.println("The correct number is larger.");
                        botMin = Math.max(botMin, guessedNumber + 1);
                    } else {//This will run if the correct number is smaller than the guessed number.
                        System.out.println("The correct number is smaller.");
                        botMax = Math.min(botMax, guessedNumber - 1);
                    }
                }
                if (!userCorrect) { //The bot plays unless user already won.
                    int botGuess = (int) (Math.random() * (botMax - botMin + 1))+botMin;
                    System.out.println("The bot guessed "+botGuess);
                    if (botGuess == randomNumber) {
                        System.out.println("The bot guessed correct!");
                        botCorrect = true;
                    } else {
                        if (botGuess < randomNumber) {
                            System.out.println("The bot was wrong! The correct number is larger.");
                            botMin = botGuess + 1;
                        } else {
                            System.out.println("The bot was wrong! The correct number is smaller.");
                            botMax = botGuess - 1;
                        }
                    }
                }

                if (userCorrect || botCorrect) break;

                System.out.println(5 - i - 1 + " guesses remain.");
            }

            if (!userCorrect && !botCorrect) {
                System.out.printf("Good Try! The number was %d.\n", randomNumber);
            }
            System.out.println("Do you want to play again?(Y/N)");
            String playAgain = sc.next();//On this line, we ask the user if they want to play again.
            if (playAgain.equalsIgnoreCase("Y")) {//Here we check if the user said "Y", but it also works with "y".
                a--;//If the if statement runs, a will decrement, causing the loop to rerun.
            }
        }
        sc.close();//Here we close the Scanner Object.
    }
}
