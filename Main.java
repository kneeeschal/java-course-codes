
import  java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


        interface length{
    void getlen();
    }

    interface breadth{
            void getbre();
    }
    class rectangle implements length,breadth{Scanner scanner=new Scanner(System.in);
            int l,b;
            public void getlen(){
                System.out.println("Enter the length of the rectangle:");
                l= scanner.nextInt();
            }
            public void getbre(){
                System.out.println("Enter the breadth of the rectangle:");
                b= scanner.nextInt();
            }
            void recarea(){
                System.out.println("The area of the rectangle is"+(l*b));
            }
    }
    class Main{
    public static void main(String args[]){
            rectangle obj=new rectangle();
            obj.getlen();
            obj.getbre();
            obj.recarea();
    }
        }

