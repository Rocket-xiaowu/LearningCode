package com.Generic;

import java.util.ArrayList;

class Student {}
class Ye {}
class Fu extends Ye {}
class Zi extends Fu {}
public class Wildcard {
    public static void main(String[] args) {
        ArrayList<Ye> list1 = new ArrayList<>();
        ArrayList<Fu> list2 = new ArrayList<>();
        ArrayList<Zi> list3 = new ArrayList<>();
        method(list1);
        method(list2);
        method(list3);
//        method(new Student()); 错误，Student不是Ye的子类
    }

/*  泛型通配符
    ? extends E : 表示E类型或者E类型的子类
    ? super E :表示E类型或者E类型的父类
*/
    public static void method(ArrayList<? extends Ye> list){

    }
}
