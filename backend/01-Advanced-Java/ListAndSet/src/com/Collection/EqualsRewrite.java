package com.Collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;

class Student{
    private int age;
    private String name;
    public Student(int age,String name){
        this.age=age;
        this.name=name;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student Student = (Student) o;
        return age == Student.age && Objects.equals(name, Student.name);
    }
}
public class EqualsRewrite {
    public static void main(String[] args) {
        Collection<Student> list = new ArrayList<>();
        list.add(new Student(18,"张三"));
        list.add(new Student(20,"李四"));
        System.out.println(list.contains(new Student(18,"张三")));
    }
}
