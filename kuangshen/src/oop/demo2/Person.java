package oop.demo2;

public class Person {

    /*
    构造器：
         1.和类名相同
         2.没有返回值
    作用：
        1.new 本质就是在调用构造方法
        2.初始化对象的值
    注意点：
        定义有参构造后，如果还想调用无参构造，那必须显式的定义一个无参构造
 */

    String name;

    // 一个类即使什么都不写，它也会存在一个方法，即构造方法（构造器）
    //默认的构造器（无参构造）  快捷键 Alt+FN+Insert
    public Person() {
    }

    // 有参构造
    public Person(String name) {
        this.name = name;
    }
}

/*
    测试（main方法中）

        // new实例化了一个person对象
        Person person = new Person("tyw");

        System.out.println(person.name);
 */
