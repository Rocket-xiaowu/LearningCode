package com.Generic;

import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args){
//      没有泛型默认是Object类，但是会出现一些问题，
//      比如无法调用数据特有的方法，因为Object中没有声明，强制类型转换可能也会出现错误
//      java因为版本遗留问题，泛型是伪泛型，底层任然是Object类，只是添加了类型检查，根据泛型来强制类型转换
        ArrayList<String> list = new ArrayList<>();
        list.add("aaa");
        list.add("bbb");
        list.add("ccc");
        list.forEach(System.out::println);
    }
}
