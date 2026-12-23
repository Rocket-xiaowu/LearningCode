package com.Collection;

import java.util.*;
import java.util.function.Consumer;

public class IteratorDemo {
    public static void main(String[] args) {
        Collection<String> list = new ArrayList<>();
        list.add("aaa");
        list.add("bbb");
        list.add("ccc");
        Iterator<String> iterator = list.iterator();
//       hasNext()当前位置是否有元素，next获取当前元素并移动到下一个位置
/*       细节：1、访问越界元素会抛出NoSuchElementException
        2、循环结束后指针不会复位，一个迭代器只能遍历一次
        3、迭代器遍历集合时，不能使用集合的remove()方法，会抛出ConcurrentModificationException(并发修改异常)
        可以使用迭代器的remove()方法
        4、循环内只使用一次next方法，否则代码逻辑可能有错误，可能报错
*/
/*        while (iterator.hasNext()){
            String next = iterator.next();
            if ("bbb".equals(next)){
                iterator.remove();
            }
            System.out.println(next);
        }*/

//        增强for循环，简化迭代
//        修改s，原数据不会改变，s只是一个临时访问变量，不是数据的引用
/*        for (String s : list) {
            if ("bbb".equals(s)){
                list.remove(s);
            }
            System.out.println(s);
        }*/

//        lambda表达式
//        底层是循环遍历的，将遍历元素传给accept方法，所以在accept中写代码逻辑
        list.forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });
//        简写
        list.forEach(s -> System.out.println(s));
        list.forEach(System.out::println);
    }
}
