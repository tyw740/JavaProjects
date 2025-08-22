package com.itheima.operator;

public class OperatorDemo2 {
    /*
        自增自减运算符：

            ++ : 让变量自身的值 + 1
            -- : 让变量自身的值 - 1

        注意：++、--只能操作变量，不能操作常量 （例：10++这种形式是错误的）

        1. 单独使用：一句代码中，只做++，或者是--

                ++，-- 在变量的前面，还是后面，是没有区别的

                代码示例：
                    int a = 10;
                    a++;   // a = a + 1;  a++和++a一致
                    System.out.println(a);  // 11
                    int b = 10;
                    b--;   // b = b - 1;  b--和--b一致
                    System.out.println(b);  //9

        2. 参与运算使用：

                ++在前：先自增，再操作

                代码示例：
                    int a = 10;
                    int b = ++a;
                    System.out.println("a=" + a);  // a = 11
                    System.out.println("b=" + b);  // b = 11
            ------------------------------------------------------------

                ++在后：先操作，再自增 （即将该变量原本记录的值提取出来做操作，然后变量再自增）

                代码示例：
                    int a = 10;
                    int b = a++;  // 先将a原本的值赋给b，然后a再自增
                    System.out.println("a=" + a);  // a = 11
                    System.out.println("b=" + b);  // b = 10

     */
    public static void main(String[] args) {

        int a = 10;
        int b = a++;  // 先将a原本的值赋给b，然后a再自增
        System.out.println("a=" + a);  // a = 11
        System.out.println("b=" + b);  // b = 10

    }
}
