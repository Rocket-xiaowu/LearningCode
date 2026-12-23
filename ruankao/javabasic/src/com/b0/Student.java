package com.b0;

public class Student {
    //   属性
    private int age;
    private String name;
    private  float score;
    protected double money;
    private String no;

    public String getNo() {
        return no;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public float getScore() {
        return score;
    }

    public double getMoney() {
        return money;
    }

    public void setNo(String no) {
        this.no = no;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setScore(float score) {
        this.score = score;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMoney(double money) {
        this.money = money;
    }
}
