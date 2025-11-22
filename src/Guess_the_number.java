import java.util.Random;
import java.util.Scanner;

class game{
int computer_guess = 0;
int user_guess = 0;
int number_of_guesses =0;
    public game(){
        Random rnd = new Random();
        computer_guess = rnd.nextInt(0,10);
    }
    public void take_user_input(int num){
        user_guess = num;
    }
    public boolean isCorrectNumber(){
        if(user_guess>computer_guess){
            System.out.println("The number is too much ");
            number_of_guesses = number_of_guesses +1;
            return false;
        }
        else if (user_guess<computer_guess){
            System.out.println("The number is too less ");
            number_of_guesses = number_of_guesses+1;
            return false;
        }
        else{
            System.out.println("Your guess is correct! 🎉🎉 ");
            System.out.println(" Number of guesses " + number_of_guesses);
            return true;
        }
    }
}
public class Guess_the_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // taking user input
        System.out.println("=".repeat(50));
        System.out.println("Welcome to the Guess the Number Game ");
        System.out.println("=".repeat(50));
        game player = new game();
        System.out.println("Enter a between 0 to 10 ");
        player.take_user_input(sc.nextInt());

        while(!player.isCorrectNumber()){ // if the user didn't guess the number properly
            System.out.println("Enter Again ");
            player.take_user_input(sc.nextInt());
        }
    }
}

