import java.util.Scanner;

public class Problem7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();

        boolean a = isArmstrong(n);
        System.out.println(a);
    }

    public static boolean isArmstrong(int n) {
        if(n<0) return false;
        int m = n;
        int count = 0;

        while(m>0){
            count ++;
            m = m/10;
        }

        m = n;
        int sum =0;
        if(m==0) sum =0;
    
        while(m>0){
            int a = m % 10;
            int pow = 1;
            for(int i=1; i<=count; i++){
                pow= pow*a;
            }
            sum = sum + pow;
            m = m/10;
        }

        return sum==n;
    }
}
