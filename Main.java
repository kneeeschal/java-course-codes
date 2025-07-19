

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    String[] fruit={"apple","mango","banana"};
    String[] vegetable={"cucumber","tomato","spinach"};
    String[][] groceries={fruit,vegetable};
    for(String[] foods: groceries
    ){
        for(String food: foods){
            System.out.println(food);
        }
    }
    }
}