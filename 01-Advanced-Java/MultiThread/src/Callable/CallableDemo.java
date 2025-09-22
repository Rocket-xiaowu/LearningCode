package Callable;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class CallableDemo {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        /*
        * 第三种方法启动线程
        * 1.定义一个类实现Callable接口
        * 2.创建Callable接口的实现类对象
        * 3.创建FutureTask类对象，构造方法中传递Callable接口实现类对象
        * 4.创建Thread类对象，构造方法中传递FutureTask对象
        * 5.调用start方法启动线程
        * */
        MyCallable mc=new MyCallable();
        FutureTask<Integer> ft=new FutureTask<>(mc);
        Thread t=new Thread(ft);
        t.start();



//        第三中的优点可以获取线程的返回值
        Integer result= ft.get();
        System.out.println(result);
    }
}
