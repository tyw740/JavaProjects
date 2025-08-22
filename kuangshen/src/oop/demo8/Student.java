package oop.demo8;

public class Student extends Person{
    @Override
    public void run() {
        System.out.println("go");
    }
}

/*
    测试
        Student s1 = new Student();
        s1.run();
        s1.sleep();


 */