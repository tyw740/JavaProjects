package com.itheima.array1;

public class ArrayDemo3 {
    public static void main(String[] args) {
        arrayTest();

    }

    /*
        数组的动态初始化：
            在初始化的时候，只需要指定数组的长度，系统就会分配默认值（初始值）

            格式：数据类型[] 数组名 = new 数据类型[长度]

            默认值的分类：
                整数：0
                小数：0.0
                布尔：false
                -----------------------------
                字符：'\u0000'   ---> Unicode字符   ---> 常见的体现是空白字符
                引用数据类型：null

                引用数据类型有：数组、类、接口     String（本质可看作是一个类）

        ------------------------------------------------------------------------


     */
    public static void arrayTest(){
        String[] arr = new String[3];
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }


     int[] arrays = {1,2,3,4,5};
        // for-Each循环(增强循环)   arrays.for回车
        for (int array : arrays) {
            //  arrays就是定义的数组   array就是数组中的每个元素
            System.out.println(array);
        }
    }
}
