package com.itheima.loop;

    /*
       for循环语句格式：

           for(初始化语句; 判断条件; 条件控制语句){
               循环体语句;
           }

       执行流程：
           1. 执行初始化语句，在整个循环过程中，只执行一次
           2. 执行判断条件，看其返回结果是true，还是false
                   false：循环结束
                   true：执行第三步
           3. 执行循环语句
           4. 执行条件控制语句
           5. 回到2继续
    */

import java.io.OutputStream;

public class ForDemo {
    public static void main(String[] args) {

    }

   /*
        for循环注意事项：
            1. for循环 {} 中定义的变量，在每一轮循环结束后，都会从内存中释放
            2. for循环 () 中定义的变量，在整个循环结束后，会从内存中释放
            3. for循环 () 和 {} 之间不要写分号;

    */
    public static void forTest1(){

        for(int i = 1; i <= 5; i++){
            int a = 10;
            System.out.println(a);
        }
        // System.out.println(a);
        // System.out.println(i);
        // 上面两行代码报错的原因是：循环结束后，a和i 两个变量已经从内存中释放，不存在了
    }

    /*
        循环嵌套：在循环语句中，继续出现循环语句
        【注意】：当循环体全部执行完一次后，下一轮循环才会开启  可以将内部循环看作是外部循环的循环体

     */
    public static void forTest2(){


    }

}
