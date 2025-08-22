package array;

public class demo2 {
    public static void main(String[] args) {

        System.out.println(f(5));

    }

    // 递归求阶乘
    /*
        1！   1
        2！   2*1
        3！   3*f(2)  f(2)=2*f(1)=2*1
        ...
     */


    public static int f(int n){

        if(n==1){
            return 1;
        }else{
            return n * f(n-1);
        }
    }
}
