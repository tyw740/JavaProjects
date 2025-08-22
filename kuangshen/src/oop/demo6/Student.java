package oop.demo6;

public class Student extends Person{

    public Student() {
        // 隐藏代码：super();  调用了父类的无参构造
        // 注意：调用父类的构造器，必须要在子类构造器的第一行
        super();
        System.out.println("Student无参执行了");
    }

    //属性
    private String name = "tyw";


    //方法
    public void print(){
        System.out.println("Stud");
    }

    public void test1(){
        print();       // Stud
        this.print();  // Stud
        super.print(); // Person

    }

    public void test2(String name){
        System.out.println(name);       // 柒柒
        System.out.println(this.name);  // tyw
        System.out.println(super.name); // chelsea

    }

}
/*
    测试
        Student student = new Student();
        // student.test2("柒柒");
        // student.test1();

 */
