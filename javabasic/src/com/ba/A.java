package com.ba;

public class A {
//    不写是在包权限段default，此关键字不能写
//    只有当前类和当前包可以访问
    String de="default";
//    private只有当前类可以访问
    private String pri="private";
//    protected只有当前包，当前类及子类可以访问
    protected String pro="protected";
//    public都可以访问，主要用于向外界提供接口
    public String pub="public";

    public void print(){
        System.out.println(de+pri+pro+pub);
    }
}
