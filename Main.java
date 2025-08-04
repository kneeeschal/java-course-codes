

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
    class first extends Thread {
    public void run() {
        for (int i = 0; i <= 10; i++) {
            try {
                System.out.println(i);
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("exception occured: " + e.getMessage());
            }
        }
    }
}
    class second extends Thread {
        public void run() {
            for (int i = 11; i <= 20; i++) {
                try {
                    System.out.println("          "+i);
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println("exception occured:" + e.getMessage());
                }
            }
        }
    }
    class third extends Thread{
    public void run(){
        for(int i=21;i<=30;i++){
            try{
                System.out.println("                       "+i);
                Thread.sleep(1500);
            }
            catch(InterruptedException e){
                System.out.println("exception occured: "+e );
            }
        }
    }
    }

    class Main{
    public static void main(String[] args){
      first first =new first(); //point to be noted calling a thread class
        // 'class_name obj_name=new class_name()'
      second second= new second();
      third third=new third();
      first.start();
      second.start();
        third.start();
        first.setPriority(Thread.MIN_PRIORITY);
        second.setPriority(Thread.NORM_PRIORITY);
        third.setPriority(Thread.MAX_PRIORITY);

    }
        }


