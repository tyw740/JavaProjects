package com.itheima.operator;

public class OperatorDemo1 {

    /*
        赋值运算符：

            1.基本赋值运算符

                = : 将等号右侧的数据，赋值给左边的变量
                int num = 10;

            2.扩展赋值运算符

                += : 将符号左右两边的数据，先做加法运算，再将结果赋值给左边
                -+ : 将符号左右两边的数据，先做减法运算，再将结果赋值给左边
                *= :
                /= :
                %= :

       -----------------------------------------------------------------------------------------------

        细节补充：

                扩展赋值运算符，内部自带类型强制转换效果

                short s = 1;
                s = s + 1;   // 会报错，s是short类型，1是int类型，s+1后的值也是int类型不能直接赋值给short类型的s
                s = (short)(s + 1);  //  s = 2
                s += 1;    // s = 2


    */
    public static void main(String[] args) {

        int num = 10;
        num -= 20;   //num = num - 20 = -10
        System.out.println(num);


        short s = 1;
        s = (short)(s + 1);

        System.out.println(s);

        short b = 1;
        b += 1;  // b = (short)(b + 1);  内部强制转换
        System.out.println(b);

        double a = 12.3;
        int c = 10;
        c += a;    //  c = (int)(c + a) = 22;
        System.out.println(c);

    }
}
