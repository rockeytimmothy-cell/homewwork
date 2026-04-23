package org.example;

public class Student extends Person{
    // 11
    public void study(){
        System.out.println(getName()+"正在学习");
    }
    //13.
    @Override
    public void eat(){
        System.out.println("不许吃");

    }

}
