package com.itheima.sort;

public class BinarySearch {

    public static void main(String[] args) {

        // 二分查找/折半查找   查找目标数字的索引
        // 前提：原数组必须是排好序的
        // 折半的条件： min <= max    min 最小索引    max 最大索引     mid 中间索引

        int[] arr = {00, 11, 22, 33, 44, 55, 66, 77, 88, 99};

        int index = binarySearch(arr,77);
        System.out.println(index);


    }

    private static int binarySearch(int[] arr, int num) {

        int min = 0;
        int max = arr.length-1;
        int mid;

        while (min <= max){

            mid = (min + max)/2;
            if(num > arr[mid]){
                min = mid + 1;
            }else if(num < arr[mid]){
                max = mid -1;
            }else{
                return mid;
            }
        }
        return -1;
    }
}
