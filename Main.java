

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


    class Main{
    public static void main(String args[]){
        String arr[]={"ram","shyam","hari"};
           try {
               System.out.println("the fifth student is"+arr[4]);

           }
           catch (ArrayIndexOutOfBoundsException e)
           {
               System.out.println("exception= "+e.getMessage());

           }
    }
        }

