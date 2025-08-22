package oop.demo6;

// 重写都是方法的重写  与属性无关  而且必须是非静态方法

    /*
        静态方法和非静态方法的区别很大！！
          静态方法是类的方法，而非静态是对象的方法

          B b = new A();
            静态：b调用B类的方法 因为b是由B类定义的
            非静态：b调用A类的方法 因为b是由A类new出来的对象

        静态方法：（不能重写）
            方法的调用只和左边定义的数据类型有关

        非静态方法才可以进行重写  并且重写的关键字只能是public 不能是private

     */
public class B {

    public  void test(){
        System.out.println("B=>test");
    }
}
