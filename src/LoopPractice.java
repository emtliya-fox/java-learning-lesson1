public class LoopPractice {
    public static void main(String[] args) {
        //把 1 到 10 打印出来
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }


//只打印偶数
        for (int j = 1; j <= 10; j++) {
            if (j % 2 == 0) {
                System.out.println(j);
            }
        }
//        倒着打印 10 到 1
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
//        累加求和1到100的和
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum = sum + i;
        }
        System.out.println("1到100的和是" + sum);

//    求阶乘（5! = 1×2×3×4×5)
        int result = 1;
        for (int k = 1; k <= 5; k++) {
            result = result * k;
        }
        System.out.println("5的阶乘是：" + result);

        int i=1;
        while (i<=5) {
            System.out.println("while第"+i+"次");
            i++;
        }
    }
}

