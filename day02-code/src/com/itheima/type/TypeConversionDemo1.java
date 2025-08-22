package com.itheima.type;

public class TypeConversionDemo1 {
    /*
        类型转换 - 隐式转换

        1. 基本的隐式转换

            介绍：将取值范围小的数据或变量，给取值范围大的变量赋值，可以直接赋值
                    - 简单记：小的给大的，可以直接给
            【取值范围】从小到大：
                byte -> short -> int -> long -> float -> double

                注意：虽然float占用4个字节，但是【取值范围】要比8个字节的long大，
                     因为小数的二进制存储形式，更加节省内存

        2. 运算中的隐式转换

            取值范围小的数据，和取值范围大的数据进行运算，小的会先提升为大的之后，再进行运算
            byte、short、char三种数据在运算的时候，都会提升为int，然后再进行运算

        -----------------------------------------------------------------

        类型转换 - 强制转换

            介绍：把一个取值范围大的数值或变量，赋值给另一个取值范围小的变量，不允许直接赋值，需要加入强制转换
            格式：目标数据类型 变量名 = （目标数据类型）被强转的数据;
            注意：强制转换【有可能】会出现精度损失

     */
    public static void main(String[] args) {

        int a = 10;
        double b = a;
        System.out.println(a);   // 10
        System.out.println(b);   // 10.0

        System.out.println("-----------------------");

        int aa = 10;
        double bb = 12.3;
        double cc = aa + bb;
        System.out.println(cc);   // 22.3

        System.out.println("-----------------------");

        byte d = 10;
        byte e = 20;
        int f = d + e;
        System.out.println(f);   // 30

        int dd = 1;
        char ee = 'a';
        int ff = dd + ee;
        System.out.println(ff);   // 98

        System.out.println("-----------------------");

        double a1 = 12.3;
        int b1 = (int) a1;
        System.out.println(b1);   // 12  （出现精度损失）

        System.out.println("-----------------------");

        int c1 = 10;
        byte d1 = (byte) c1;
        System.out.println(d1);   // 10  （没有出现精度损失）

    }
}
