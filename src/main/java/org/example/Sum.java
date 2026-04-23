package org.example;
//10.
public class Sum {
    public int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        // 1. 创建对象
        Sum sum = new Sum();

        // 2. 调用求和方法
        int result = sum.add(10, 20);

        // 3. 输出结果
        System.out.println("10 + 20 = " + result);
    }
}
