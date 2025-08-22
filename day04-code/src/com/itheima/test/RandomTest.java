package com.itheima.test;

import jdk.swing.interop.SwingInterOpUtils;

import java.util.Random;
import java.util.Scanner;

public class RandomTest {
    public static void main(String[] args) {
        guessNumber();
    }

    /*
        需求：实现猜数字小游戏

        1. 使用Random产生一个1~100之间的随机数  --->  RandomNumber  (系统生成)
        2. 使用Scanner从键盘录入用户猜的数据    --->  ScNumber (用户输入)
        3. 对比
     */
    public static void guessNumber(){
        Random r = new Random();
        Scanner sc = new Scanner(System.in);

        // 1. 使用Random产生一个1~100之间的随机数  --->  RandomNumber  (系统生成)
        int RandomNumber = r.nextInt(100) + 1;
        while (true){

            // 2. 使用Scanner从键盘录入用户猜的数据    --->  ScNumber (用户输入)
            System.out.println("请输入：");
            int ScNumber = sc.nextInt();

            // 3. 对比
            if(ScNumber < RandomNumber){
                System.out.println("猜小了！");
            }else if(ScNumber > RandomNumber){
                System.out.println("猜大了！");
            }else{
                System.out.println("猜对了！");
                break;
            }
        }
        System.out.println("恭喜！");

    }
}
