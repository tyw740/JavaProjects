package oop.demo9;

// 类可以实现接口 通过implements关键字     接口（可以实现伪多继承
// 抽象类是 extends 继承                抽象类（单继承
// 实现了接口的类 就必须重写接口中的方法
public class UserServiceImpl implements UserService,TimeService{

    // 快捷键重写所有方法  ctrl+i （光标放在类名上
    @Override
    public void add(String name) {

    }

    @Override
    public void delete(String name) {

    }

    @Override
    public void update(String name) {

    }

    @Override
    public void query(String name) {

    }

    @Override
    public void timer() {

    }
}
