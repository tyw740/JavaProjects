package com.itheima.test;

public class ArrayTest2 {
    public static void main(String[] args) {

        int[] arr1 = {5, 44, 33, 55, 22};
        int[] arr2 = {100, 50, 20, 90, 90};

        int max = getMax(arr2);
        System.out.println("最高分为：" + max);

        int min = getMin(arr2);
        System.out.println("最低分为：" + min);

        int sum = getSum(arr2);
        System.out.println("总成绩为：" + sum);

        double avg = getAvg(arr2);
        System.out.println("平均值为：" + avg);

        int count = getCount(arr2);
        System.out.println("低于平均分的人数为：" + count);

    }

    /*
        需求：已知数组元素为 {5，44，33，55，22} 请找出数组中最大值并打印在控制台

        分析：
            1. 第一名选手上台（假设第一个元素就是最大值）
            2. 遍历数组，获取到每一个元素
            3. 逐个比较
            4. 记录更大的元素

     */

    /*
        需求：已知学生成绩为 100，50，20，90，90
            1. 找出最大值，并打印在控制台   getMax(){}
            2. 找出最小值，并打印在控制台   getMin(){}
            3. 求总成绩，并打印在控制台     getSum(){}
            4. 计算出平均值，并打印在控制台  getAvg(){}
            5. 统计出低于平均值元素的个数    getCount(){}

     */
    //  求最大值
    public static int getMax(int[] arr){

        // int[] arr = {5, 44, 33, 55, 22};
        // 1. 第一位选手上台（假设第一个元素就是最大值）
        int max = arr[0];
        // 2. 遍历数组，获取每一个元素
        for (int i = 1; i < arr.length; i++) { // 因为第一名选手已经上台，所以索引从1开始而不是从0开始
            // 3. 逐个比较
            if(arr[i] > max){
                // 4. 记录更大的元素
                 max = arr[i];
            }
        }
        return max;
    }

    //  求最小值
    public static int getMin(int[] arr){
        int min = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }
        return min;
    }

    //  求总成绩
    public static int getSum(int[] arr){
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }

    //  求平均值
    public static double getAvg(int[] arr){
        int sum = getSum(arr);
        double avg =  (sum * 1.0) / arr.length;
        return avg;
    }

    //  统计低于平均值的个数
    public static int getCount(int[] arr){
        int count = 0;
        double avg = getAvg(arr);
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] < avg){
                count++;
            }
        }
        return count;
    }

}
