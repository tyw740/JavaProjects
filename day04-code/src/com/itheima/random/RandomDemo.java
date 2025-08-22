package com.itheima.random;

// 1. 找random符咒
import java.util.Random;

public class RandomDemo {
    public static void main(String[] args) {
        randomTest();
    }

    /*
        Random产生随机数

     */
    public static void randomTest(){
        // 2. 召唤random精灵
        Random r = new Random();

        // 3. 指挥精灵产生随机数
        for(int i = 1; i <= 20; i++){
            int num  = r.nextInt(100);   //  此时的范围为0~100，不包含100
            System.out.println(num);
        }

        System.out.println("--------------------");

        //  需求：产生20~80之间的随机数

        for(int i = 1; i <= 20; i++){
            int num = r.nextInt(61) + 20;
            System.out.println(num);
        }

    }
}
