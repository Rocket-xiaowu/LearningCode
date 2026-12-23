package Synchronous;
class MyThread extends Thread {
    static int ticket = 0;
    static final Object obj = new Object();
    @Override
    public void run() {
        while (true){
//            obj 对象锁,任意的对象但是必须唯一
//            锁只能有一把，即只能有一个入口，若不唯一则等于没写锁
//            还可以使用类名.class，字节码文件对象也是唯一的
            synchronized (obj){
                if(ticket<100){
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    ticket++;
                    System.out.println(getName() + "正在卖第" + ticket + "张票");
                }else{
                    break;
                }
            }
        }
    }
}
public class Synchronous {
    public static void main(String[] args) throws InterruptedException {
        MyThread t1=new MyThread();
        MyThread t2=new MyThread();
        MyThread t3=new MyThread();

        t1.setName("窗口1");
        t2.setName("窗口2");
        t3.setName("窗口3");

        t1.start();
        t2.start();
        t3.start();
    }
}
