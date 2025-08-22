package com.itheima.test;

public class ForTest {

    /*
        思路积累：
                1. 今后若遇到的需求是：累计求和xxx, 就要联想到求和变量sum
                2. 今后若遇到的需求是：统计xxx, 就要联想到计数器变量count
     */

    public static void main(String[] args) {
        // 生成方法返回值的快捷键： 1. 方法名().var + 回车    2. ctrl + alt + V
        int result = getSum2();
        System.out.println("1~100之间的偶数和为："+ result);

        System.out.println("------------------------");

        daffodilNumber();

        System.out.println("-------------------------");

        int count = daffodilCount();
        System.out.println("水仙花数有"+ count + "个");

        System.out.println("-------------------------");
        printRectangle();

        System.out.println("-------------------------");
        printTriangle();

        System.out.println("-------------------------");
        print99();

    }

    /*
        需求：求 1 ~ 100 之间的偶数和，并把求和结果打印在控制台
     */
    // 如果方法()可以算出具体的结果，要将结果值return回去，再在main方法中调用
   public static int getSum1(){
       // 1. 定义求和变量，准备记录累加的结果
       int sum = 0;

       // 2. 用for循环，获取1~100之间的每一个数据
       for(int i = 1; i <= 100; i++){
           // i : 1~100之间的每一个数据

           // 3. 在循环中加入if判断，筛选出偶数
           if(i % 2 == 0){

               // 4. 累加求和
               sum += i;
           }
       }

       return sum;
   }

   public static int getSum2(){
       int sum = 0;
       for(int i = 2; i <= 100; i += 2){
           // i = 2、4、6、8....
           sum += i;
       }

       return sum;
   }

    /*
        需求：在控制台输出所有的水仙花数
        原则：
              1. 水仙花数是一个三位数(所以肯定是100~999之间)
              2. 水仙花数的个位、十位、百位的数字立方和等于原数
     */
    public static void daffodilNumber(){
        // 1. 获取所有的三位数
        for(int i =100; i <= 999; i++){

            // 2. 获取三位数的个位、十位、百位
            int ge = i % 10;
            int shi = i / 10 % 10;
            int bai = i / 100;

            // 3. if语句判断水仙花数
            if(ge*ge*ge + shi*shi*shi + bai*bai*bai == i){

                // 4. 打印水仙花数
                System.out.println(i);
            }

        }
    }

    /*
       需求：统计水仙花数的个数

    */
    public static int daffodilCount(){
        // 1. 定义一个计数器变量，准备统计水仙花数的个数
        int count = 0;

        for(int i =100; i <= 999; i++){

            int ge = i % 10;
            int shi = i / 10 % 10;
            int bai = i / 100;

            if(ge*ge*ge + shi*shi*shi + bai*bai*bai == i){
                // 2. 找到水仙花数，让计数器变量自增
                System.out.println(i);
                count++;
            }
        }
        // 3. 将计数器变量所记录的值返回
        return count;
    }

    /*
        需求：在控制台使用 * 打印4行5列的矩形
                *****
                *****
                *****
                *****

                System.out.println();   打印数据后，有换行效果
                System.out.print();     打印数据后，没有换行效果

     */
    public static void printRectangle(){
        // i控制行数
        for(int i = 1; i <= 4; i++){
            // j控制列数
            for(int j = 1; j <=5; j++){
                System.out.print("*");
            }
            System.out.println();
        }

    }

     /*
        需求：在控制台使用 * 打印5行的直角三角形
                *
                **
                ***
                ****
                *****

     */
    public static void printTriangle(){
        // i控制行数
        for(int i = 1; i <= 5; i++){
            // j控制列数  此时需要j按1、2、3、4、5的顺序变化
            for(int j = 1; j <=i ;j++){
                System.out.print("*");
            }
            System.out.println();
        }

    }

    /*
        需求：在控制台打印出 99乘法表

            1*1=1
            1*2=2 2*2=4
            1*3=3 2*3=6 3*3=9
            1*4=4 2*4=8 3*4=12 4*4=16
            1*5=5 2*5=10 3*5=15 4*5=20 5*5=25
            ...

         代码思路：
            1. 先打印出9行9列的矩形
            2. 改进为9行的直角三角形
            3. 再改进为 99乘法表

         规律：
               乘号左侧数据：每一行都是从1开始，逐个+1的进行增长   -->  j
               乘号右侧数据：在每一行中，数据都是固定不变的       -->  i

     */
    public static void print99(){
        // i控制行数
        for(int i = 1; i <= 9; i++){
            // j控制列数
            for(int j = 1; j <= i; j++){
                System.out.print(j + "*" + i + "=" + j*i + "\t");
            }
            System.out.println();
        }

    }


}
