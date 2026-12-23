package com.Collection;

import java.util.*;

public class CollectionDemo {
    public static void main(String[] args) {
/*
        public boolean add(E e)
        public void clear()
        public boolean remove(E e)
        public boolean contains(Object o)
        public boolean isEmpty()
        public int size()
*/
        Collection<String> list = new ArrayList<>();

//      成功添加返回true，Collection都是成功的，Set集合中添加重复的元素会失败false
        list.add("aaa");
        list.add("bbb");
        list.add("ccc");

//        list.clear();
        System.out.println(list);

//      成功返回true，失败返回false
//      只能传入对象，不能传入索引
        list.remove("bbb");
        System.out.println(list);

//      底层是equals实现的，如果是自定义对象，要重写equals方法
        boolean result=list.contains("aaa");
        System.out.println(result);

        System.out.println(list.isEmpty());
        System.out.println(list.size());
    }
}
