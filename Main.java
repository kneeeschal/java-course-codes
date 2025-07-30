
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String args[]){
    rectangle area=new rectangle();
    area.getdata();
    area.showdata();
    }

    }
    class rectangle{
        Scanner scanner= new Scanner(System.in);
        double l,b,area;
        void getdata(){
            System.out.print("Enter the length of the rectangle:");
            l=scanner.nextDouble();
            System.out.print("Enter the breadth of the rectangle:");
            b=scanner.nextDouble();
        }
        void showdata(){
            area=l*b;
            System.out.printf("the area of the rectangle is %.3f",area);
        }
    }
