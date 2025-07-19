
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //questions
        //options
        //answer
        //guess
        Scanner scanner=new Scanner(System.in);
        int[] answer={4,3,1};
        int score=0;
        String[] questions = {"Who is the father of computer?",
                "What component is thee brain of the computer?", "Which is the main" +
                " memory of computer?"};
        String[][] options = {{"1.Ram","2.Shyam","3.Hari","4.Charles Babbage "},
                            {"1.keyboard","2.mouse","3.CPU","4.monitor"},
                            {"1.RAM","2.ROM","3.HDD","4.CD-ROM"},
                            };
        for(int i=0;i< questions.length;i++){
            System.out.println(questions[i]);
            for(int j=0;j<4;j++){
                System.out.println(options[i][j]);
            }
            System.out.println("Enter your answer:");
            int guess= scanner.nextInt();
            if(guess==answer[i]){
                score++;
                    System.out.println("correct answer!!");
            }
                    else {
                        System.out.println("incorrect answer!!");
                }
        }
        System.out.println("your score is "+score);


}
}