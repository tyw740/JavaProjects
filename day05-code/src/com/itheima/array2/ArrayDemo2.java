package com.itheima.array2;

public class ArrayDemo2 {
    /*
        二维数组的静态初始化：

          格式：
             数据类型[][] 数组名 = new 数据类型[][] {{元素1,元素2},{元素1,元素2}}   // 完整格式
             数组类型[][] 数组名 = {{元素1,元素2},{元素1,元素2}}    // 简化格式

        二维数组的动态初始化：

          格式：数据类型[][] 数组名 = new 数据类型[m][n];
                m表示这个二维数组，可以存放多少个一维数组
                n表示每一个一维数组，可以存放多少个数据


     */
    public static void main(String[] args) {

        //  问题：能不能将提前创建好的一维数组，直接存入二维数组中？
        //  回答：是可以的

        int[] arr1 = {11, 22, 33};
        int[] arr2 = {44, 55, 66};

        int[][] arr = new int[2][3];

        arr[0] = arr1;  //  二维数组的第一个索引
        arr[1] = arr2;  //  二维数组的第二个索引

        //  遍历二维数组
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.println(arr[i][j]);

            }
        }


    }


}
