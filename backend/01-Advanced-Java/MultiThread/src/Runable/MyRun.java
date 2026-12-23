package Runable;

public class MyRun implements Runnable{

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
//            Thread.currentThread()获取当前线程的对象
            System.out.println(Thread.currentThread().getName()+"hello world");
        }
    }
}
