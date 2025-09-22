package com.Generic;

import java.util.ArrayList;
import java.util.Arrays;

public class MyArrayList<T> {
    public Object[] obj=new Object[10];
    int size=0;

    public boolean add(T e){
        obj[size]=e;
        size++;
        return true;
    }
    public T get(int index){
        return (T)obj[index];
    }
    public String toString(){
        return Arrays.toString(obj);
     }

     public static <E> void addAll(ArrayList<E> list,E[] e){
         for (E e1 : e) {
             list.add(e1);
         }
     }
}
