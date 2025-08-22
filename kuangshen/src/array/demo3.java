package array;

import java.util.Arrays;

public class demo3 {
    public static void main(String[] args) {
        int[] a = {1,23,9,77,10,55,66,740};
        // 第一种写法
        System.out.println(Arrays.toString(sort(a)));

        // 第二种写法
        int[] sort = sort(a);  // 调用完我们自己写的排序方法后，返回一个排序后的数组
        System.out.println(Arrays.toString(sort));
    }

    /*
        冒泡排序
        1.比较数组中，两个相邻的元素，如果第一个比第二个大，就交换他们的位置
        2.每一次比较，都会产生一个最大或者最小的数字
        3.下一轮则可以少一次排序
        4.依次循环，直到结束
     */
    public static int[] sort(int[] array){
        //临时变量
        int temp = 0;

        //  外层循环，判断我们要循环多少次
        for (int i = 0 ; i < array.length-1; i++) {
            //  内层循环，比较判断两个元素大小，然后交换位置
            for (int j = 0; j < array.length-1-i; j++) {
                if(array[j+1]>array[j]){
                    temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                }
            }
        }
        return array;
    }

}
