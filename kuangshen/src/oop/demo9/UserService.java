package oop.demo9;

// 定义接口的关键字 interface
// 接口中只有约束
// 接口都需要有实现类   在实现类中重写接口中的约束方法
public interface UserService {
    // 接口中所有的定义其实都是抽象的 （默认是public abstract

    void add(String name);
    void delete(String name);
    void update(String name);
    void query(String name);



}
