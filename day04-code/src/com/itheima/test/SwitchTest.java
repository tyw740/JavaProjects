package com.itheima.test;

import java.util.Scanner;

public class SwitchTest {
    public static void main(String[] args) {
        switchTest3();
    }

    /*
         需求：键盘录入一个数值， 1~5：输出工作日   6~7；输出休息日
     */
    public static void switchTest1(){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入：");
        int week = sc.nextInt();

        switch(week){
            case 1:
                System.out.println("工作日");
                break;
            case 2:
                System.out.println("工作日");
                break;
            case 3:
                System.out.println("工作日");
                break;
            case 4:
                System.out.println("工作日");
                break;
            case 5:
                System.out.println("工作日");
                break;
            case 6:
                System.out.println("休息日");
                break;
            case 7:
                System.out.println("休息日");
                break;
            default:
                System.out.println("您的输入有误");
                break;
        }
    }

    public static void switchTest2(){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入：");
        int week = sc.nextInt();

        switch (week){
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("工作日");
                break;
            case 6:
            case 7:
                System.out.println("休息日");
                break;
            default:
                System.out.println("您的输入有误");
                break;
        }
    }

    public static void switchTest3(){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入：");
        int week = sc.nextInt();

        switch (week){
            case 1, 2, 3, 4, 5 -> System.out.println("工作日");
            case 6, 7 -> System.out.println("休息日");
            default -> System.out.println("您的输入有误");
        }

    }

}
