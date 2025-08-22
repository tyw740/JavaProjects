package oop.demo6;

// 继承
public class A extends B {

//    public  void test(){
//        System.out.println("A=>test");
//    }


    @Override  // 重写方法
    public void test() {
        // super.test();
        System.out.println("A=>test");
    }
}

/*
    测试
        A a = new A();
        a.test();  // A

        // 父类的引用指向了子类
        B b = new A(); // 子类重写了父类的方法
        b.test();  // A
 */