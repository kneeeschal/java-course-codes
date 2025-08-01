
import  java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class animal{
    void eat(){
        System.out.println("Animals eat to survive");
    }
}
class dog extends animal {
    void eat() {
        super.eat();
        System.out.println("Dogs eat meat.");
    }

    public static void main(String args[]) {
    dog d=new dog();
    d.eat();
    }
}