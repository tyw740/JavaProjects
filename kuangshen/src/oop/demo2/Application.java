package oop.demo2;

import oop.demo2.Person;

public class Application {
    public static void main(String[] args) {

        // 类：抽象的，要将其实例化 --> new 类名();
        // 类实例化后会返回一个自己的对象！！

        Person person = new Person("tyw");
        System.out.println(person.name);

    }
}
