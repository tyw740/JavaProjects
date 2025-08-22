package com.itheima.operator;

public class OperatorDemo4 {
    /*
        短路逻辑运算符： &&  ||

             && ：具有短路效果，左边为false，右边就不用执行了
                    左边为true，右边还要继续执行
             & ：没有短路效果，无论左边是true还是false，右边都要继续执行

             || ： 具有短路效果，左边为true，右边就不执行了
                    左边为false，右边还要继续执行
             | ： 没有短路效果，无论左边是true还是false，右边都要继续执行

    ---------------------------------------------------------------------

             常用的逻辑运算符： &&  ||  !

     */

    public static void main(String[] args) {

        int x = 3;
        int y = 4;

        boolean result1 = ++x > 5 & y-- < 4;  //  ++在前先自增再比较， --在后先比较再自减

        System.out.println(x);        // 4
        System.out.println(y);        // 3
        System.out.println(result1);  // false & false = false

        System.out.println("-------------------------");

        int a = 3;
        int b = 4;

        boolean result2 = ++a > 5 && b-- < 4;

        System.out.println(a);        // 4
        System.out.println(b);        // 4
        System.out.println(result2);  // false

    }
}

