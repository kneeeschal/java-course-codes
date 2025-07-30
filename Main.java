
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.print("How many numbers you want to find average of?: ");
        int k=scanner.nextInt();
        int[] nums=new int[k];
        int sum=0;
        System.out.print("please,enter the numbers:");
        for(int i=0;i< nums.length;i++){
            nums[i]=scanner.nextInt();

            sum+=nums[i];
        }
        System.out.println("The average of these numbers is  \n"+sum/k);



        }
}
