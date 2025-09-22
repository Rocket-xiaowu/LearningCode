package Synchronous;
class Test implements Runnable {
    int ticket = 0;
    //    同步方法
    public void run() {
        while (true){
            if (extracted()) break;
        }
    }

//    同步方法不能指定锁
//    非静态方法锁对象是this
//    实现Runnable的类，创建线程的对象只有一个，this唯一，所以这种方法只能用在第三种
//    静态方法锁对象是当前类字节码文件对象
    private synchronized boolean extracted() {
        if(ticket<100){
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            ticket++;
            System.out.println(Thread.currentThread().getName() + "正在卖第" + ticket + "张票");
        }else{
            return true;
        }
        return false;
    }
}
public class MyRunable {
    public static void main(String[] args) {
        Test t=new Test();
        Thread t1=new Thread(t);
        Thread t2=new Thread(t);
        Thread t3=new Thread(t);

        t1.setName("窗口1");
        t2.setName("窗口2");
        t3.setName("窗口3");

        t1.start();
        t2.start();
        t3.start();
    }
}
