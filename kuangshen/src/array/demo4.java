package array;

public class demo4 {
    public static void main(String[] args) {

        int[][] array1 = new int[11][11];
        array1[1][2] = 1;
        array1[2][3] = 2;
        System.out.println("输出原始的数据");

        for (int[] ints : array1) {
            for (int anInt : ints) {
                System.out.print(anInt+"\t");
            }
            System.out.println();
        }

        // 转换为稀疏数组保存
        // 1.统计有效数字个数 (sum  元素不为0就有效 sum+1
        int sum = 0;
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array1[i].length; j++) {
                if(array1[i][j]!=0){
                    sum++;
                }
            }
        }
        System.out.println("有效值的个数："+sum);
        // 2.创建稀疏数组
        int[][] array2 = new int[sum+1][3];
        array2[0][0] = 11;
        array2[0][1] = 11;
        array2[0][2] = sum;
        // 3.遍历二维数组，将非0的值存放进稀疏数组
        int count = 0;  //  稀疏数组的行数(从第0行开始
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array1[i].length; j++) {
                if(array1[i][j]!=0){
                    count++;
                    array2[count][0] = i;  // 第几行
                    array2[count][1] = j;  // 第几列
                    array2[count][2] = array1[i][j];  // 值
                }
            }
        }

        // 4.输出稀疏数组
        System.out.println("稀疏数组为：");
        for (int i = 0; i < array2.length; i++) {
                System.out.println(array2[i][0]+"\t"+
                        array2[i][1]+"\t"+
                        array2[i][2]+"\t");
        }

    }
}
