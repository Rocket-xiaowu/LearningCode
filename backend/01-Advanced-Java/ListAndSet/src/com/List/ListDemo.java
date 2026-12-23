package com.List;

import java.util.*;

public class ListDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("aaa");
        list.add("bbb");
        list.add("ccc");
//      在指定位置添加元素，原元素后移
        list.add(1,"ddd");
        System.out.println(list);
//      删除指定索引元素，并返回该元素
        list.remove(1);
        System.out.println(list);
//      修改指定索引元素
        list.set(1,"eee");
        System.out.println(list);
//      获取指定索引元素
        System.out.println(list.get(1));
    }
}
