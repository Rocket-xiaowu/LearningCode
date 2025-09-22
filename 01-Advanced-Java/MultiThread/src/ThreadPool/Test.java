package ThreadPool;

import java.util.concurrent.*;

class MyRunable implements Runnable{
    public void run(){
        for (int i = 1; i <= 100; i++) {
            System.out.println(Thread.currentThread().getName()+"------"+i);
        }
    }
}
public class Test {
    public static void main(String[] args) {
//        获取线程池对象
//        1.工具类Executors
        ExecutorService pool1= Executors.newCachedThreadPool();
//        2.手动创建线程池
        ThreadPoolExecutor pool2=new ThreadPoolExecutor(3,6,60, TimeUnit.SECONDS,new ArrayBlockingQueue<>(5), new ThreadPoolExecutor.AbortPolicy());
//        提交任务
        pool1.submit(new MyRunable());
//        销毁线程池（一般不销毁）
        pool1.shutdown();
    }
}
