class Mythread extends Thread{
    @Override
    public void run() {
       for(int i=1;i<=5;i++) {
           System.out.println("child thread:" + i);
           System.out.println(Mythread.currentThread().getName());
       }
    }
}
//by runnalble thread best way
class Mythread2 implements Runnable{
    //tells the task to thread
    @Override
    public void run() {
        for(int i=0;i<5;i++){
            System.out.println("child 2: "+i);
        }
    }
}

public class ThreadTest {
    public static void main(String[] args) {
        //1.how to create thread: create class and make object
        Mythread t1=new Mythread();
        t1.start();//thread create here
        Mythread2 t2=new Mythread2();
        Thread thread=new Thread(t2);
        thread.start();

        for(int i=1;i<=5;i++){
            System.out.println("main thread: "+i);
        }
    }
}
