package com.itheima.variable;

public class VariableDemo2 {
    /*
        变量的注意事项：
            1. 变量名不允许重复定义
            2. 一条语句，可以定义出多个变量，中间必须使用逗号分隔
            3. 变量在使用之前，必须完成赋值
            4. TODO：变量的作用域
     */
    public static void main(String[] args) {
        int salary = 12000;

        //1. 变量名不允许重复定义
        //int salary = 15000;
        System.out.println(salary);

        //2. 一条语句，可以定义出多个变量，中间需要使用逗号分隔
        int a = 1, b = 2, c = 3;
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

        //3. 变量在使用之前，必须完成赋值
        int num;
        num = 10;
        System.out.println(num);
    }
}
