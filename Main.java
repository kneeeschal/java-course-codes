

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

    class InvalidAgeException extends Exception{
        public InvalidAgeException(String msg) {
            super(msg);
        }
    }
    class Main{
    static void canvote(int age) throws InvalidAgeException{

            if(age<18){
                throw new InvalidAgeException("you are still kid, you cannot vote!!!");
            }
            else{
                System.out.println("you can vote!!!!");
            }


    }
    public static void main(String[] args){
       try {
           canvote(20);
           canvote(10);
       }
       catch(InvalidAgeException e){
        System.out.println("exception occured= "+e.getMessage());
        }

    }
        }

