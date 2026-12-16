public class Practice {
    public static void main(String[] args) {
        // 练习1：判断成绩
        int score = 85;
        if (score >= 90) {
            System.out.println("优秀");
        } else if (score >= 60) {
            System.out.println("及格");
        } else {
            System.out.println("不及格");
        }

        // 练习2：循环打印 1 到 5
        for (int i = 1; i <= 5; i++) {
            System.out.println("第 " + i + " 次");
        }

        // 练习3：求和 1+2+3+...+100
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum = sum + i;
        }
        System.out.println("1到100的和是：" + sum);
    }
}