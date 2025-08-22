package oop.demo2;

// 学生类
public class Student {
    //  一个类中就存在两种东西 -- 属性和方法 (根据不同的类定义不同的属性和方法
    // 属性 (数据)
    String name;
    int age;

    // 方法 (行为)
    public void study(){
        System.out.println(this.name+"在学习");
    }


}

/*
    测试方法（main函数中）

        // 类：抽象的，要将其实例化 --> new 类名();
        // 类实例化后会返回一个自己的对象！！
        // student对象就是一个Student类的具体实例

        Student student = new Student();
        Student sariel = new Student();
        Student chelsea = new Student();

        sariel.name = "齐司礼";
        sariel.age = 3000;
        System.out.println(sariel.name);
        System.out.println(sariel.age);

        chelsea.name = "tyw";
        chelsea.age = 25;
        System.out.println(chelsea.name);
        System.out.println(chelsea.age);


 */
