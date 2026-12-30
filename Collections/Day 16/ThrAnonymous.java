
class Thread2 implements  Runnable{
    public void run(){
        for(int i=0;i<10;i++){
            System.out.println("Hello");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {}
        }
    }
}

public class ThrAnonymous {
    public static void main(String[] args) throws InterruptedException {
        Runnable  t1 = ()->
        {
            for(int i=0;i<10;i++){
            System.out.println(i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {}
        }
        };
        Thread2 t2 = new Thread2();
        Thread task1 = new Thread(t1);
        Thread task2 = new Thread(t2);
        task1.start();
        task1.join();
        task2.start();
    }
}
