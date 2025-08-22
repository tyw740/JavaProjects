package com.itheima.test;

public class OperatorTest2 {
    /*
        练习题：看程序说结果
     */
    public static void main(String[] args) {

        int x = 10;
        int y = x++;  // y = 10, x = 11
        int z = ++y;  // y = 11, z = 11

        System.out.println("x=" + x);  // x = 11
        System.out.println("y=" + y);  // y = 11
        System.out.println("z=" + z);  // z = 11

        System.out.println("-------------------------");

        int a = 3;
        int b = (++a) + (a++) + (a * 10);  // b = 4 + 4 + (5 * 10)
        System.out.println("a=" + a);  // a = 5
        System.out.println("b=" + b);  // b = 58

    }
}
