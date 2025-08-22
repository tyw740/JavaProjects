package oop.demo4;

public class Student {

    // 属性
    // 属性私有化
    private String name;
    private int Id;
    private int age;
    private char sex;

    // 方法
    // 提供一些可以操作这些属性的方法
    // 提供一些public的get、set方法

    // get 获得这个数据
    public String getName(){
        return this.name;
    }

    // set 给这个数据设置值
    public void setName(String name){
        this.name = name;
    }

}
/*
    测试
        Student s1 = new Student();
        s1.setName("tyw");
        System.out.println(s1.getName());


 */