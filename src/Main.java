import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //JAVA HANGMAN GAME

        String filePath = "words.txt";
        ArrayList<String> words = new ArrayList<>();
            //reading files is a dangerous code, I need to use try and catch

        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            String line;
            while((line = reader.readLine()) !=null){
                words.add(line.trim()); //trim removes whitespaces

            }
        }
        catch(FileNotFoundException e){
            System.out.println("Could not find file");
        }
        catch(IOException e){
            System.out.println("Could not read file");
        }

        Random random = new Random();
        String word = words.get(random.nextInt(words.size()));

       // System.out.println(word);

        //System.out.println(words);

        //setup secret word:
        //String word = "pizza";

        Scanner scanner = new Scanner(System.in);
        //creating array list , in new ArrayList this time I don't need to put anything in <>:
        ArrayList<Character> wordState = new ArrayList<>();
        //add variable to track wrong guesses
        int wrongGuesses = 0;

        //creating wordState underscore for every letter within our word
        // will create a for loop that will cycle once for every letter in our word
        for(int i = 0; i < word.length(); i++){
            wordState.add('_');
            }
        System.out.println("************************");
        System.out.println("Welcome to Java Hangman!");
        System.out.println("************************");

        while(wrongGuesses < 6){

            System.out.print(getHangmanArt(wrongGuesses));
            //System.out.println(getHangmanArt(6)); for testing

            //customizing prints
            System.out.print("Word: ");

            //for every character in our array list of worState we are going to display an underscore with
            // no formatting
            //using enhanced for loop we have to list the data type of what
            // we are cycling through array of character Char, a common convention with
            // enhanced for loops is to name each letter c, because char is a datatype
            //for evert character of c in our array list our array lis is named wordState
            // will do the following:

            for(char c : wordState){
                System.out.print(c + " ");
            }
            System.out.println();

            //User input:
            System.out.print("Guess a letter: ");
            char guess = scanner.next().toLowerCase().charAt(0);  //.charAt(0) this means 0 give me only 1 character
            // using .next user input will be string , not character.

            if(word.indexOf(guess) >= 0){
                System.out.println("Correct guess!");

                for(int i = 0; i < word.length(); i++){
                    if(word.charAt(i) == guess){ //take my word in this example Pizza, give me the first character!
                        wordState.set(i, guess);
                    }
                }
                //WIN process outside of loop
                // take arraylist, call contains method, pass in underscore character
                if(!wordState.contains('_')){
                    System.out.print(getHangmanArt(wrongGuesses));
                    System.out.println("You WIN!");
                    System.out.println("The word was: " + word);
                    break; //break out from  the loop

                }
            }
            else{
                wrongGuesses++;//tracking wrong guesses
                System.out.println("Wrong guess!");
            }


        }
        if(wrongGuesses >= 6){
            System.out.println(getHangmanArt(wrongGuesses));
            System.out.println("GAME OVER!");
            System.out.println("The word was: " + word);
        }

        scanner.close();
    }
    //ASCI art , based on the number of wrong guesses that we have
    static String getHangmanArt(int wrongGuesses) {

        return switch(wrongGuesses){
            case 0 -> """
                      
                      
                      
                      """;
            case 1 -> """
                       o
                    
                    
                      """;
            case 2 -> """
                       o
                       |
                    
                      """;
            case 3 -> """
                       o
                      /|
                    
                      """;
            case 4 -> """
                       o
                      /|\\
                    
                      """;
            case 5 -> """
                       o
                      /|\\
                      /
                      """;
            case 6 -> """
                       o
                      /|\\
                      / \\
                      """;
            default ->"";

        }; // switch is with '};' ends with semicolon

    }
}
