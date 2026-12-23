package genericStudy;
//T是泛型变元或者类型形参，此时Box是 泛型类 类型
class Box<T>{
     private T data;
     public Box(T data){
         this.data=data;
     }

    public T getData() {
        return data;
    }
}
public class genericStudy {
    public static void main(String[] args) {
//        想要指定泛型类的类型，只能是引用类型，不能是简单类型，Box<int>:错误
//        基本类型：int/float/double/char/boolean等等
//        引用类型：class/Integer/Float/Double/Character/Boolean/String/interface
        Box<Integer> box=new Box<>(10);
    }
}
