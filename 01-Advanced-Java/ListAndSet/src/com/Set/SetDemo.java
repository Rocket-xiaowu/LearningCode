package com.Set;
import java.util.Comparator;
import java.util.Set;
import java.util.HashSet;
import java.util.TreeSet;

public class SetDemo {
    public static void main(String[] args) {
        /*
        * HashSet基于哈希表，数组，链表实现，无序，不允许重复元素
        * LinkedHashSet基于哈希表，数组，链表，红黑树实现，有序，不允许重复元素
        * 自定义对象，重写hashCode和equals方法
        *
        * TreeSet基于红黑树实现，可排序，不允许重复元素
        * 自定义对象，要实现Comparable接口，或使用比较器
        * */
        Set<String> setDemo = new HashSet<>();
        setDemo.add("hello");
        setDemo.add("world");
        setDemo.add("hello");

        setDemo.forEach(System.out::println);

/*        TreeSet<String> ts = new TreeSet<>(new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                int i=o1.length()-o2.length();
                i=i==0?o1.compareTo(o2):i;
                return i;
            }
        });*/
//        lambda表达式
        TreeSet<String> ts = new TreeSet<>((o1, o2)->{
            int i=o1.length()-o2.length();
            i=i==0?o1.compareTo(o2):i;
            return i;
        });
        ts.add("abc");
        ts.add("abd");
        ts.add("a");
        System.out.println(ts);
    }
}
