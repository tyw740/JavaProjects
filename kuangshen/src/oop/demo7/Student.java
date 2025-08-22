package oop.demo7;

public class Student extends Person{

    @Override
    public void run() {
        // super.run();
        System.out.println("walk");
    }

    public void eat(){
        System.out.println("eat");
    }

    @Override
    public void laugh() {
        super.laugh();
    }
}
/*
    测试

        // 一个对象的实际类型是确定的
        // new Student();
        // new Person();

        // 但可以指向的引用类型就不确定了： 父类的引用指向子类
        // Student 子类，能调用的方法都是自己的或者继承父类的
        Student s1 = new Student();
        // Person  父类，可以指向子类，但是不能调用子类独有的方法
        Person s2 = new Student();  // 父类的引用指向子类

        // 对象能执行哪些方法，主要看对象左边的类型，和右边关系不大
        // s2是 Person类的  所以只能执行run、laugh 不能执行eat（是子类独有的）
        s2.run();  // 子类重写了父类的方法，执行子类的方法
        s1.run();
        s1.eat();
        s2.laugh();

 */