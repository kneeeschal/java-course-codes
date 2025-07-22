
import java.util.Scanner;
import java.util.Random;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        String[] options = {"rock", "paper", "scissor"};
        String check="yes";
        String playerchoice;
        String computerchoice;
        System.out.println("*********Rock,paper,scissor***********");

        do {
            System.out.println("Enter your move: ");
            playerchoice = scanner.nextLine().toLowerCase();
            if (!playerchoice.equals("rock") && !playerchoice.equals("paper")
                    && !playerchoice.equals("scissor")) {
                System.out.println("Invalid choice!!!!!try again");
                continue;
            } else {
                computerchoice = options[rand.nextInt(3)];
                System.out.println("Computers move: \n" + computerchoice);
                if (playerchoice.equals(computerchoice)) {
                    System.out.println("Its a tie!");
                } else if (playerchoice.equals("rock") && computerchoice.equals("scissor")) {
                    System.out.println("you win!");
                } else if (playerchoice.equals("scissor") && computerchoice.equals("paper")) {
                    System.out.println("you win!");
                } else if (playerchoice.equals("paper") && computerchoice.equals("rock")) {
                    System.out.println("you win!");
                } else {
                    System.out.println("you lose!");
                }
                System.out.print("Wanna play again?(yes/no)");
                check=scanner.nextLine().toLowerCase();
            }
        }while(check.equals("yes"));
        System.out.print("thanks for playing!!!!!");
    }

}
