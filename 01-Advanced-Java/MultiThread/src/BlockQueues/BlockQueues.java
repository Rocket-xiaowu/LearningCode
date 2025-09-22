package BlockQueues;

import java.util.concurrent.ArrayBlockingQueue;

class Cook extends Thread{
    ArrayBlockingQueue<Integer> queue;
    public Cook(ArrayBlockingQueue<Integer> queue){
        this.queue=queue;
    }
    public void run(){
        while(true){
            try{
                queue.put(1);
                System.out.println("Cooking");
            }catch(Exception e){
                e.printStackTrace();
            }
        }
    }
}
class Customer extends Thread{
    ArrayBlockingQueue<Integer> queue;
    public Customer(ArrayBlockingQueue<Integer> queue){
        this.queue=queue;
    }
    public void run(){
        while(true){
            try{
                queue.take();
                System.out.println("Eating");
            }catch(Exception e){
                e.printStackTrace();
            }
        }
    }
}
public class BlockQueues {
    public static void main(String[] args){
        ArrayBlockingQueue<Integer> queue=new ArrayBlockingQueue<>(1);
//        阻塞队列就不需要使用锁，底层已经实现了锁

        Cook cook=new Cook(queue);
        Customer customer=new Customer(queue);

        cook.start();
        customer.start();
    }
}
