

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

    class main{
    public static void main(String[] args){
      Thread first =new first();
      Thread second= new second();
      first.start();
      second.start();
        }
        }


