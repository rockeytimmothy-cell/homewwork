package org.example;

public class Test {

    public static void main(String[] args) {
        // 1.
        String s = "ikun";
        int num = 100;
        byte b =1;
        short a =2;
        long     c =1122;
        float f =1.0f;
        double d = 1.1;
        boolean flag = false;
        // 2.
        double e = num;
        System.out.println("int转double：" + e);
        double pi = 3.14159;
        int k = (int) pi;
        System.out.println("double强转int：" + k);
        // 3.
        int[] arr1 = new int[5];
        arr1[0] = 1;


        int[] arr2 = {1,2,4};
        //4.
        for (int i:arr2){
            System.out.print(i+"\t");
        }
        System.out.println(arr1[0]);

        // 5.
        Name5_6 n =new Name5_6();

        n.show();
        //6.
        n.show("ikun");
        //8.
        P7 p =new P7("ikun",18);
        System.out.println(p.getAge());
        System.out.println(p.getName());
        p.setAge(200);
        p.setName("vampire");
        System.out.println(p.getAge());
        System.out.println(p.getName());

        // 14
        Animal animal = new Dog();
        animal.eat();
        animal =new Cat();
        animal.eat();

        //15,16
        Dog dog = new Dog();
        dog.run();
        dog.bark();
        //17
        dog.name();
        //18
        System.out.println(animal instanceof Cat);

        //19
        try{
            // try块中存放可能会产生异常的代码
            System.out.println(1/0);
        }catch (Exception exception) {
            exception.printStackTrace();
            System.out.println("除数不能为0");
        }
        //20
        String hello = "hello";
        hello += " world";
        System.out.println("String: " + hello);

        StringBuffer sb = new StringBuffer("hello");
        sb.append(" world");
        System.out.println("StringBuffer: " + sb);


        StringBuilder sbd = new StringBuilder("hello");
        sbd.append(" world");
        System.out.println("StringBuilder: " + sbd);
        //21
        String str = "HelloJava";

        System.out.println("长度：" + str.length());

        System.out.println("是否等于HelloJava：" + str.equals("HelloJava"));

        System.out.println("下标2字符：" + str.charAt(2));

        System.out.println("截取0-5：" + str.substring(0, 5));

        System.out.println("是否包含Java：" + str.contains("Java"));









    }

}
