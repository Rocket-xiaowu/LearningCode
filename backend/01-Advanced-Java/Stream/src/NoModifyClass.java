import java.util.*;

public class NoModifyClass {
    public static void main(String[] args) {
        List<String> list=List.of("a","b","c");
        System.out.println(list);
//        list.add("d");//运行会报错

        Set<String> set=Set.of("a","b","c");
        System.out.println(set);
//        set.add("d");//运行会报错

        Map<String,Integer> map=Map.of("a",1,"b",2,"c",3);
        System.out.println(map);
//        map.put("d",4);//运行会报错

//        HashMap转不可变Map
//        底层原理
        Map<String,Integer> map0=Map.ofEntries(new HashMap<String,Integer>().entrySet().toArray(new Map.Entry[0]));
//        jdk10 开始
        Map<String,Integer> map1=Map.copyOf(new HashMap<>());
    }
}
