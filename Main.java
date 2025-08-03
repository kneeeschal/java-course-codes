

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
    class A{
        int x,y;
        int add(int num1,int num2){
            x=num1;
            y=num2;
            return (x+y);
        }
    }
        interface  B{
            int multiply();
        }
        class C extends A implements  B{
            public int multiply(){
                return (x*y);
            }
        }

    class Main{
    public static void main(String args[]){
            C obj=new C();
            System.out.println(obj.add(10,20));
        System.out.println(obj.multiply());

    }
        }

