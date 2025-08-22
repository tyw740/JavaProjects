package com.itheima.test;

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.stream.Stream;


public class StreamDemo {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        list.add("林青霞");
        list.add("张无忌");
        list.add("赵敏");
        list.add("张曼玉");
        list.add("王祖贤");
        list.add("柳岩");
        list.add("张敏");

        list.stream().filter(s -> s.startsWith("张")).filter(s -> s.length() == 3).forEach(s -> System.out.println(s));

//        list.stream().filter(s -> s.startsWith("张")).filter(s -> s.length() == 3).forEach(new Consumer<String>() {
//            @Override
//            public void accept(String s) {
//                System.out.println(s);
//            }
//        });




    }
}
