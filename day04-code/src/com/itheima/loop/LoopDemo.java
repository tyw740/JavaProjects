package com.itheima.loop;

import java.util.Scanner;

public class LoopDemo {
    public static void main(String[] args) {

    }

  /*
        for循环 和 while循环 (先判断后执行)
        do...while循环 (先执行后判断)

        for循环：用于控制循环的那个变量，在循环结束后，就会从内存中消失，循环结束后，不能继续使用

        while循环：用于控制循环的那个变量，在循环结束后，不会从内存中消失，循环结束后，可以继续使用

        【注意】：for循环和while循环没有本质上的区别，
                用for循环可以实现的案例用while循环也可以实现，反之同理
                以后写代码的时候，明确循环次数的时候大多用for循环，不明确循环次数的时候大多用while循环


     */
    public static void method(){

        for(int i = 1; i <= 5; i++){

        }
        //  System.out.println(i);  此时代码会报错，因为循环结束后，变量i已经从内存中释放了

        int i = 1;
        while(i <= 5){
            System.out.println("---");
            i++;
        }
        System.out.println(i);   //  循环虽然结束了  但变量i还可以继续使用
    }

}
