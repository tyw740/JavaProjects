package com.itheima.loop;

public class DoWhileDemo {
    public static void main(String[] args) {
        doWhileTest();

    }

    /*
        do...while循环格式：

            初始化语句;
            do {
                循环体语句;
                条件控制语句;
            }while(判断条件)；

        执行流程：
            1. 执行初始化语句
            2. 执行循环体语句
            3. 执行条件控制语句
            4. 执行判断条件，看其返回结果是true还是false
                    false：循环结束
                    true：回到第二步继续

        特点：无论判断条件是否满足，都至少执行一次循环体
     */
    public static void doWhileTest(){
        for(int i= 1; i <= 5; i++){
            System.out.println("黑马程序员");
        }

        System.out.println("------------------");

        int i =1;
        do{
            System.out.println("黑马程序员");
            i++;
        }while(i <= 5);

    }

}
