package com.itheima.file;

import java.io.File;

public class FileTest2 {

    public static void main(String[] args) {
        File dir = FileTest1.getDir();
        printJavaFile(dir);
    }

    public static void printJavaFile(File dir){
        File[] files = dir.listFiles();

        for (File file : files) {
            if(file.isFile()){
                if(file.getName().endsWith(".java")){
                    System.out.println(file);
                }

            }else{
                if(file.listFiles() != null){
                    printJavaFile(file);
                }

            }
        }


    }

}
