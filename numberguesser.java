
import java.util.Scanner;

class NumberGuesser {
    public static void main(String[] args) {

        double randomMultiplier = Math.random();
        int randomNumber = (int) (randomMultiplier * 1000);

        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the Number Guesser Game!");
        System.out.println(
            "I have selected a random number between 0 and 1000. Can you guess what it is?");
        

        int tries = 0;

        while(true){
            int guess = sc.nextInt();
            tries++;

            if (guess < randomNumber) {
                System.out.println("Your guess is too low. Try again!");
            } else if (guess > randomNumber) {
                System.out.println("Your guess is too high. Try again!");
            } else {
                System.out.println("Congratulations! You've guessed the number " + randomNumber + " in " + tries + " tries.");
                break;
            }
        }
        
        sc.close(); // Good practice to close the Scanner
    }
}