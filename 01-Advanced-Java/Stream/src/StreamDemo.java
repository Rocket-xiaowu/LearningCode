import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.stream.Stream;

public class StreamDemo {
    public static void main(String[] args) {
//        一个流只能使用一次，使用完成会被关闭，所以推荐使用链式编程

//        单列集合的Stream
        ArrayList<String> list=new ArrayList<>();
        Collections.addAll(list,"a","b","c","d");
        list.stream().filter(s->s.contains("a")).forEach(System.out::println);

//        双列集合的Stream
        HashMap<String,Integer> map=new HashMap<>();
        map.put("a",1);
        map.put("b",2);
        map.put("c",3);
        map.put("d",4);
        map.entrySet().stream().filter(entry->entry.getKey().contains("a")).forEach(System.out::println);

//        数组的Stream
        String[] arr={"a","b","c","d"};
        Arrays.stream(arr).filter(s->s.contains("a")).forEach(System.out::println);

//        零散数组的 Stream（前提是类型相同）
        Stream.of("a","b","c","d").filter(s->s.contains("a")).forEach(System.out::println);

//        limit获取前几个元素
        Stream.of("a","b","c","d").limit(3).forEach(System.out::print);
        System.out.println();
//        skip跳过前几个元素
        Stream.of("a","b","c","d").skip(2).forEach(System.out::print);
        System.out.println();
//        distinct去重（依赖于hashCode和equals方法）
        Stream.of("a","b","c","d","a").distinct().forEach(System.out::print);
        System.out.println();
//        concat连接两个流
        Stream.concat(Stream.of("a","b"),Stream.of("c","d")).forEach(System.out::print);
        System.out.println();
//        终结方法
//        forEach略
//        count统计个数
        System.out.println(Stream.of("a","b","c","d").count());
    }
}
