
import java.util.Scanner;
import java.util.Random;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("*****************");
        System.out.println("Welcome to the SLOT GAME!!!!!");
        System.out.println("*****************");
        double balance=100;
        int bet;
        int payout;
        String[] row= new String[3];
        while(balance>0){
            System.out.println("Enter the bet amount: ");
            bet=scanner.nextInt();
            if(bet>balance){
                System.out.println("YOU DONOT HAVE SUFFICIENT BALANCE!!!!");
                continue;
            }
            else if(bet<=0){
                System.out.println("INVALID BET AMOUNT!!!try again");
                continue;
            }
            balance-=bet;
            System.out.println("Spinning......");
            row=spinrow();
            printrow(row);
            payout=payout(row,bet);
            if(payout>0){

            }


        }


        scanner.close();
    }
    static String[] spinrow() {
        String[] symbols = {"@", "&", "#", "$", "%"};
        Random random = new Random();
        String[] row = new String[3];
        for (int i = 0; i < 3; i++) {
            row[i] = symbols[random.nextInt(symbols.length)];
        }

    return row;
    }
    static  void printrow(String[] row){
        System.out.print("  "+ String.join(" | ",row));
    }
    static int payout(String[] row, int bet) {
        if (row[0].equals(row[1]) && row[1].equals(row[2])) {
            return switch (row[0]) {
                case "@" -> bet * 30;
                case "&" -> bet * 40;
                case "%" -> bet * 50;
                case "#" -> bet * 60;
                case "$" -> bet * 100;
                default -> 0;
            };
        }
        return 0;
    }


}

