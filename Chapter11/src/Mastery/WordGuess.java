package Mastery;

import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class WordGuess {

    public static void main(String[] args) {
        final String FLAG = "0";

        File wordFile = new File("../Chapter11/src/Mastery/words.txt");

        FileReader fileReader = null;

        BufferedReader bufferedReader = null;

        Random random = new Random();

        int numWords = 0, wordToGuess = 0;
        String secretWord = "";
        String wordSoFar = "", updatedWord = "";
        String letterGuess = "", wordGuess = "";
        int numGuesses = 0;

        try {

            fileReader = new FileReader(wordFile);


            bufferedReader = new BufferedReader(fileReader);


            String line = bufferedReader.readLine();
            while (line != null) {
                numWords++;
                line = bufferedReader.readLine();
            }
            bufferedReader.close();
            fileReader.close();


            wordToGuess = random.nextInt(numWords) + 1;


            fileReader = new FileReader(wordFile);
            bufferedReader = new BufferedReader(fileReader);


            for (int i = 1; i <= wordToGuess; i++) {

                secretWord = bufferedReader.readLine();
            }
            if (secretWord != null) {
                secretWord = secretWord.trim().toUpperCase();
            }


            bufferedReader.close();
            fileReader.close();

        } catch (IOException e) {
            System.out.println("Error reading the file.");
            System.err.println("IOException: " + e.getMessage());
        }

        Scanner input = new Scanner(System.in);


        System.out.println("WordGuess game.\n");


        for (int i = 0; i < secretWord.length(); i++) {
            wordSoFar += "-";
        }
        

        System.out.println(wordSoFar + "\n");


        do {

            System.out.print("Enter a letter (" + FLAG + " to guess entire word): ");
            letterGuess = input.nextLine().toUpperCase();

            if (!letterGuess.equals(FLAG)) {

                numGuesses++;


                if (secretWord.indexOf(letterGuess) >= 0) {
                    updatedWord = wordSoFar.substring(0, secretWord.indexOf(letterGuess));
                    updatedWord += letterGuess;
                    updatedWord += wordSoFar.substring(secretWord.indexOf(letterGuess) + 1, wordSoFar.length());
                    wordSoFar = updatedWord;
                }


                System.out.println(wordSoFar + "\n");
            }

        } while (!letterGuess.equals(FLAG) && !wordSoFar.equals(secretWord));


        if (letterGuess.equals(FLAG)) {
            System.out.print("What is your guess? ");
            wordGuess = input.nextLine().toUpperCase();
        }

        if (wordGuess.equals(secretWord) || wordSoFar.equals(secretWord)) {
            System.out.println("You won!");
        } else {
            System.out.println("You lose.");
        }

        System.out.println("The secret word is " + secretWord);
        System.out.println("You made " + numGuesses + " guesses.");

        input.close();
    }
}
