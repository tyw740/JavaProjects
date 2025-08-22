package com.itheima.sort;

import java.util.Arrays;

public class SelectSort {

    public static void main(String[] args) {

        int[] arr = {00,11,55,66,77};
        int temp = 0;

        // 第一种
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = i+1; j < arr.length; j++) {

                if(arr[i]>arr[j]){
                    temp = arr[j];
                    arr[j] = arr[i];
                    arr[i] = temp;
                }

            }
        }

        System.out.println(Arrays.toString(arr));


        // 第二种
/*
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = 1; j < arr.length; j++) {

                if(arr[j-1]>arr[j]){
                    temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                }

            }
        }

        System.out.println(Arrays.toString(arr));
 */
    }

}

