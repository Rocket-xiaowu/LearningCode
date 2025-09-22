package Thread;

public class ThreadDemo {
    public static void main(String[] args) {
        /*
        * 第一种启动方法
        * 1.定义一个类继承Thread类
        * 2.重写Thread类中的run方法
        * 3.创建Thread类的子类对象
        * 4.调用start方法启动线程
        * */

        MyThread myThread1=new MyThread();
        MyThread myThread2=new MyThread();

        myThread1.setName("线程1");
        myThread2.setName("线程2");

        myThread1.start();
        myThread2.start();
    }
}
