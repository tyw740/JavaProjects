package oop.demo1;

public class demo03 {
    public static void main(String[] args) {
        int a = 1;
        System.out.println(a);
        demo03.change(a);
        System.out.println(a);
    }

    public static void change(int a){
        a = 10;

    }
}
