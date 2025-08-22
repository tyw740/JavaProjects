package com.itheima.test;

public class MethodTest {

    // void 关键字，标识当前方法没有返回值

//    public static void main(String[] args) {
//        getMax();
//
//    }

    /*
        需求： 定义一个方法，方法中定义出两个整数变量，求出最大值并打印在控制台
     */
//   public static void getMax(){
//       int num1 = 10;
//       int num2 = 20;
//
//       int max = num1 > num2 ? num1 : num2;
//
//       System.out.println(max);
//
//   }

    public static void main(String[] args) {
        int result = getMax(20,30);

        // check(result);
        // print(result);

        System.out.println(result);

    }

    public static int  getMax(int num1, int num2){

        int max = num1 > num2 ? num1 : num2;

        return max;


    }


}
