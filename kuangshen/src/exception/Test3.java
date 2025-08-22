package exception;

public class Test3 {

    public static void main(String[] args) {

        try {
            new Test3().test(1,0);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
        }
    }

    // 假设在方法中，处理不了这个异常 就在方法上抛出异常   关键字：throws
    public void test(int a,int b) throws ArithmeticException{

        if(b==0){
            throw new ArithmeticException(); // 主动抛出的异常  throw一般在方法内部使用
        }
    }
}
