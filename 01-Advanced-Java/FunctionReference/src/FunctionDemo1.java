import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class FunctionDemo1 {
    public static void main(String[] args) {
        Integer[] arr={3,5,4,8,1};
//        Arrays.sort(arr,(a,b)->a-b);
        Arrays.sort(arr,FunctionDemo1::sub);
        System.out.println(Arrays.toString(arr));
//        引用静态方法----类名::方法名
//        引用实例方法----对象（对象名，this，super）::方法名
//        引用构造方法----类名::new
//        类名引用成员方法----类名::方法名
        ArrayList<String> list=new ArrayList<>();
        Collections.addAll(list,"aaa","bbb","ccc");
        list.stream().map(String::toUpperCase).forEach(System.out::println);
    }
    public static int sub(int a,int b){
        return a-b;
    }
}
