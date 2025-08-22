package com.itheima.array2;

public class ArrayDemo1 {
    /*
        【注意】：二维数组在存储一维数组的时候，具体存储的是一维数组的地址值

        定义：二维数组是一种容器。该容器用于存储一维数组
        使用思路：今后若要操作的多组数据，属于同一组数据，就可以考虑使用二维数组进行维护

        二维数组的静态初始化格式：
                数据类型[][] 数组名 = new 数据类型[][] {{元素1,元素2},{元素1,元素2}}   // 完整格式
                数组类型[][] 数组名 = {{元素1,元素2},{元素1,元素2}}    // 简化格式

        二维数组的元素访问格式：

                数组名[m索引][n索引]:
                m索引：指定访问哪一个一维数组
                n索引：访问一维数组中的哪一个元素

     */

    public static void main(String[] args) {
//        int[][] arr = {
//                {11, 22, 33},
//                {44, 55, 66}
//        };
//
//        System.out.println(arr);  //  [[I@776ec8df  (arr中存的是数组的内存地址)
//
//        System.out.println(arr[0]);  //  [I@4eec7777
//        System.out.println(arr[1]);  //  [I@3b07d329
//
//        System.out.println(arr[1][1]);  //  55
//        System.out.println(arr[0][2]);  //  33
//
//        System.out.println("----------------------");

        // 二维数组的遍历
        int [][] arrays = {{1,2},{2,3},{3,4}};
        for (int i = 0; i < arrays.length; i++) {
            for (int j = 0; j < arrays[i].length; j++) {
                System.out.println(arrays[i][j]);
            }

            }

    }

}
