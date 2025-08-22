package exception;

public class Test2 {
    public static void main(String[] args) {

        int a = 1;
        int b = 0;

        // 捕获异常快捷键  选中要检查的语句 ctrl + alt + t
        try {
            System.out.println(a/b);
        } catch (Exception e) {  // e是 Exception 类或其子类的实例  通过e可以访问异常的详细信息
            e.printStackTrace();  // 打印错误的栈信息
            System.out.println("发生异常: " + e.getMessage()); // 输出异常信息
        } finally {
        }

    }
}
