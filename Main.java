

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


    class Main{
    static void canvote(int age){
        try{
            if(age<18){
                throw new ArithmeticException("you are still kid, you cannot vote!!!");
            }
            else{
                System.out.println("you can vote!!!!");
            }
        }
        catch(Exception e){
        System.out.println("Exception="+e.getMessage());
        }
    }
    public static void main(String args[]){
        canvote(20);
        canvote(10);

    }
        }

