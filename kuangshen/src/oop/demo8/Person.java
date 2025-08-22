package oop.demo8;

// 抽象类 只是对子类的约束
// 抽象类是有构造器的   但是抽象类不能被实例化  即不可以 new Person()
public abstract class Person {

    // 抽象方法 强制子类必须对其进行重写
    // 只有方法名 没有具体的方法实现 没有方法体
    public abstract void run();

    // 抽象类中可以有非抽象的方法   但是抽象方法必须在抽象类下
    public void sleep(){
        System.out.println("zzz");
    }



}
