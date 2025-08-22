package oop.demo5;

// 在Java中，所有的类，都默认直接或者间接继承Object类
// 人  父类
public class Person {

    // 属性(一般最好属性私有，方法公有)
    private int money = 10_0000_0000;

    // 方法
    public void say(){
        System.out.println("说了一句话");

    }

    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
    }

}
