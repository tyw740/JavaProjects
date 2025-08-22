package com.itheima.array1;

public class ArrayDemo2 {
    public static void main(String[] args) {
        arrayTest();

    }

    /*
        数组的元素访问格式：
                数组名[索引];    //  目的：从数组元素中取出数据供后续使用

                索引：数组容器中空间所对应的编号，编号从0开始，逐个+1增长

     */
    public static void arrayTest(){
        int[] arr = {11, 22, 33, 44, 55,};

        // 取出数组中 22 元素，打印在控制台
        System.out.println(arr[1]);

        // 判断数组中第一个元素，是奇数还是偶数
        if(arr[0] % 2 == 0){
            System.out.println(arr[0] + "是偶数");
        }else {
            System.out.println(arr[0] + "是奇数");
        }

        // 修改数组中第三个元素为 66
        arr[2] = 66;
        System.out.println(arr[2]);

        // 根据数组中第四个元素，决定在控制台打印多少次 HelloWorld
        for(int i = 1; i <= arr[3]; i++){
            System.out.println("HelloWorld");
        }
    }
}
