package org.example;

public class Dog extends Animal implements bark,Run {
    @Override
    public void eat() {
        System.out.println("吃骨头");
    }
    @Override
    public void bark(){
        System.out.println("bark");
    }
    @Override
    public void run(){
        System.out.println( " Dog在跑，速度：" + speed);
    }
    //17
    public void name(){
        System.out.println(super.name);
    }

}
