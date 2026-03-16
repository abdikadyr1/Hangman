package hangman;

import java.util.*;

public class Main {

    private static boolean gameNotOver = true;
    private static Words words = new Words();

    public static void main(String [] args) {
        Scanner scanner = new Scanner(System.in);
        startGameRound(scanner);
    }
    public static void startGameRound(Scanner scanner) {
        while(true) {

            System.out.println("""
                    Welcome to Hangman! 
                    
                    Choose one option:
                    1. Start new game.
                    2. Exit
                    """);


            try {
                int choice = scanner.nextInt();
                if (choice == 1) {
                    gameNotOver = true;
                    startGameLoop(scanner);
                }
                else if (choice == 2) {
                    System.out.println("See you soon!");
                    break;
                }
                else {
                    System.out.println("Invalid option, try again!");
                }
            }
            catch (java.util.InputMismatchException e) {
                System.out.println("An invalid choice, try again! ");
                scanner.nextLine();
            }
        }
    }
    public static void startGameLoop(Scanner scanner) {
                String word = words.getRandomWord();
                int wordLength = word.length();
                Set<Character> usedLetters = new HashSet<>();

                String hiddenWord = "";

                for(int i = 0; i < wordLength; i++) {
                    hiddenWord += "*";
                }
                StringBuilder sb = new StringBuilder(hiddenWord);
                int tries = 6, miss = 0;


                while(gameNotOver){

                    System.out.println("THE WORD: " + hiddenWord);
                    System.out.println("Miss: " + miss);
                    System.out.println("Tries left: " + tries + "\n");

                    updateHang(miss);

                    System.out.println("Used letters: " + usedLetters);

                    System.out.println("Write your letter:");
                    String inputLetter = scanner.next();



                    boolean containsLetter = false;


                    if(isValidLetter(inputLetter)) {

                        for(int i = 0; i < wordLength; i++) {
                            if(inputLetter.charAt(0) == word.charAt(i)) {
                                sb.setCharAt(i, inputLetter.charAt(0));
                                hiddenWord = sb.toString();

                                containsLetter = true;
                            }
                        }

                        if(!containsLetter && !usedLetters.contains(inputLetter.charAt(0))) {
                            tries--;
                            miss++;
                        }

                        usedLetters.add(inputLetter.charAt(0));

                        checkGameState(word, hiddenWord, tries);
                    }
                    else {
                        System.out.println("Invalid input, letter should be in english and lowercase.");
                        System.out.println("Try again!");
                    }


                }
    }

    public static void updateHang(int miss) {
        switch (miss) {
            case 0:
                System.out.println("""
                                      +---+
                                      |   |
                                          |
                                          |
                                          |
                                          |
                                    =========
                                    """);
                break;

            case 1:
                System.out.println("""
                                      +---+
                                      |   |
                                      O   |
                                          |
                                          |
                                          |
                                    =========
                                    """);
                break;

            case 2:
                System.out.println("""
                                      +---+
                                      |   |
                                      O   |
                                      |   |
                                          |
                                          |
                                    =========
                                    """);
                break;

            case 3:
                System.out.println("""
                                      +---+
                                      |   |
                                      O   |
                                     /|   |
                                          |
                                          |
                                    =========
                                    """);
                break;

            case 4:
                System.out.println("""
                                      +---+
                                      |   |
                                      O   |
                                     /|\\  |
                                          |
                                          |
                                    =========
                                    """);
                break;

            case 5:
                System.out.println("""
                                      +---+
                                      |   |
                                      O   |
                                     /|\\  |
                                     /    |
                                          |
                                    =========
                                    """);
                break;
        }
    }
    public static void checkGameState(String word, String hiddenWord, int tries) {
        if(hiddenWord.equals(word)) {
            System.out.println(word.toUpperCase());
            System.out.println("You won!" + "\n");

            gameNotOver = false;

        }
        if(tries == 0 && !hiddenWord.equals(word)) {
            System.out.println();
            System.out.println("""
                                      +---+
                                      |   |
                                      O   |
                                     /|\\  |
                                     / \\  |
                                          |
                                    =========
                                    """);

            System.out.println("You lost (");
            System.out.println("The word was: " + word + "\n" + "\n");
            gameNotOver = false;

        }
    }

    public static boolean isValidLetter(String letter) {
        return (letter.charAt(0) >= 97 && letter.charAt(0) <= 122);
    }

}
