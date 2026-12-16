public class LoopPractice1 {
    public static void main(String[] args) {
        int i=1;
        int sum=0;
        while(i<=100) {
            sum=sum+i;
            i++;

        }
        System.out.println(sum);


        int j=1;
        while(j<=20) {
            if (j % 2 == 0) {
                System.out.println(j);
            }
        j++;
    }
        int k=10;
        while(k>=1) {
            System.out.println(k);
            k--;
        }

         int su=1;
        int l=1;
        while( l<=5) {
            su=l*su;

            l++;
        } System.out.println(su);
    }

}
