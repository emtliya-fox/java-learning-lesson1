public class LoopPractice4 {
    public static void main(String[] args) {
//        int i = 1;
//        while (i %7!=0) {
//            i++;
//
//        }System.out.println(i);

//求一个整数有多少位
//        int num =12345;
//        int count = 0;
//    while (num > 0) {
//       num = num / 10;
//        count ++;
//    }
//        System.out.println(count);


                int num = 12345;
                int result = 0;

                while (num > 0) {
                    // 这三行你来写
                    // 1. 取最后一位
                    // 2. 拼到 result 后面
                    // 3. 去掉最后一位
                    int digit = num % 10;          // 1. 取最后一位
                    result = result * 10 + digit;  // 2. 拼上去
                    num = num / 10;                // 3. 去掉最后一位
                }

                System.out.println(result);   // 54321
            }
        }
        



