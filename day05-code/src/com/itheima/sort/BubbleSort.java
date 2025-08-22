package com.itheima.sort;

import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {

        int[] arr = {00,11,55,66,77};
        int temp = 0;

        for (int i = 1; i < arr.length; i++) {
            for (int j = 0; j < arr.length-1-i; j++) {

                if(arr[j]>arr[j+1]){
                    temp = arr[j+1];
                    arr[j+1] = arr[j];
                    arr[j] = arr[j+1];
                }
            }
        }
        System.out.println(Arrays.toString(arr));

    }
}
