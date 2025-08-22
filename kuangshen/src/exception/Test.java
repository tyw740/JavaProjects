package exception;

public class Test {
    public static void main(String[] args) {

        int a = 1;
        int b = 0;

        // 假设要捕获多个异常 要从小到大 （Throwable是最大的
        try{ // try 用来监控区域
            System.out.println(a/b);
        }catch (Error e){  //用来捕获  格式： catch (想要捕获的异常类型)
            System.out.println("Error");
        }catch (Exception e){
            System.out.println("Exception");
        }catch (Throwable t){
            System.out.println("Throwable");
        }finally { // 处理善后工作  确保资源释放或清理操作（如关闭文件、数据库连接等）   有时候也可以不要finally
            System.out.println("finally");
        }
    }
}
