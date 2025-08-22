package com.itheima.args;

public class ArgsTest1_1 {
    public static void main(String[] args) {
        int number = 100;   //  在调用完change方法之后   栈内存中变为 int number = 200；
        System.out.println("调用change方法之前：" + number);   //  100
        int result = change(number);  //  return将number=200的值返回到这里
        System.out.println("调用change方法之后：" + result);   //  200
    }

    public static int change(int number){
        number = 200;
        return number;   //  从哪里调用的方法  return就把结果返回到哪里去
    }
}
