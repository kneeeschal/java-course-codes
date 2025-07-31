
import  java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static  void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        rectangle r = new rectangle();
        square s = new square();
        int l, b;
        System.out.println("Enter the length and breadth:\n");
        l = scanner.nextInt();
        b = scanner.nextInt();
        r.showdata(l, b);
        r.rectarea();
        s.showdata(l,b);
        s.sqarea();
    }
}
    class Values{
    int l,b;
    void showdata(int len,int bre){
        l=len;
        b=bre;
    }
    }
    class rectangle extends Values{
    void rectarea(){
        System.out.println("The area of the rectangle is "+(l*b));
    }
    }
    class square extends Values{
    void sqarea(){
        System.out.println("The area of the square is "+Math.pow(l,2));
    }
    }

