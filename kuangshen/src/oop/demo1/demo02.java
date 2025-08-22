package oop.demo1;

public class demo02 {
    public static void main(String[] args) {

//       int add = demo02.add(1, 2);

//       int add = new demo02().add(1, 2);

        demo02 sum = new demo02();
        int a = sum.add(1, 2);
        System.out.println(a);

    }

    public  int  add(int a, int b){
        return a+b;
    }
}
