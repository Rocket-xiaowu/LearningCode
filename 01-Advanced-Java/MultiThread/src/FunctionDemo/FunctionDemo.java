package FunctionDemo;
class MyThread extends Thread{
    public MyThread() {
    }

    public MyThread(String name) {
//        构造方法也可以设置名字
        super(name);
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
/*            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }*/
            System.out.println(getName() + "hello world");

//            当前线程执行完后出让线程，会尽可能的均匀
            Thread.yield();
        }
    }
}
public class FunctionDemo {
    public static void main(String[] args) throws InterruptedException {
        /*
        * setName,
        * getName,
        * currentThread,当前线程
        * sleep休眠
        * yield让步
        * join,等待线程结束
        * setPriority,设置优先级,最小1最大10默认5
        * setDaemon,设置守护线程,默认false,true表示守护线程,主线程结束守护线程结束(即其他非守护线程结束，它也会结束)
        * */
        MyThread t1=new MyThread();
        MyThread t2=new MyThread();

//        默认name是Thread-X，X从0开始递增
        t1.setName("线程1");
        t2.setName("线程2");

//        只是获得线程的概率，不是一定的优先级
        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.MAX_PRIORITY);

        t1.setDaemon(false);
        t2.setDaemon(true);

        t1.start();
        t2.start();

        t1.join();//将当前线程加入到t1线程，当前线程会等待t1线程结束
        System.out.println(t1.getPriority());
    }
}
