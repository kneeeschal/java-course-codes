
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int row,col;
        System.out.print("enter the no of rows and columns:\nRows:\n");
                row=scanner.nextInt();
                System.out.println("columns:");
                col=scanner.nextInt();
                int[][] A=new int[row][col];
                int[][] B=new int[row][col];
                int[][] sum=new int[row][col];
                System.out.print("Enter the numbers of first element:");
        for(int i=0;i< row;i++){
            for(int j=0;j<col;j++){
                        A[i][j]=scanner.nextInt();
                    }
                }
        System.out.print("Enter the numbers of second element:");

        for(int i=0;i< row;i++){
            for(int j=0;j<col;j++){
                                B[i][j]=scanner.nextInt();

                            }
                        }
        System.out.print("the sum of the matrices is\n");
                for(int i=0;i< row;i++){
                    for(int j=0;j<col;j++){
                       sum[i][j]=A[i][j]+ B[i][j];
                       System.out.println(sum[i][j]+" ");
                    }
                    System.out.println();
                }

        }

    }
