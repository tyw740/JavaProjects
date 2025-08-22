package com.itheima.operator;

public class OperatorDemo1 {
    /*
        算数运算符：

        +
        -
        *
     --------------------------------------------------
        / : 整数相除，结果只能得到整数，想要得到带有小数的结果，需要有小数参与运算
        % : 取模，作用是用来取余数的

     */
    public static void main(String[] args) {
        System.out.println(5 / 2);
        System.out.println(5.0 / 2);
        System.out.println(5 / 2.0);
        System.out.println(5.0 / 2.0);

        System.out.println("----------------------");

        System.out.println(5 % 2);   // 5 / 2 = 2...1
        System.out.println(4 % 2);   // 4 / 2 = 2...0
        System.out.println(2 % 5);   // 2 / 5 = 0...2

    }
}
