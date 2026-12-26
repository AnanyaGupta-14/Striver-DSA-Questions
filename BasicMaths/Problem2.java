
import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        n = Math.abs(n);
        int m = n;
        int count = 0;

        if(n==0){
            System.out.println("0");
        }

        while(n>0){
            int a = n % 10;
            if(a%2 != 0) count++;
            n = n/ 10;
        }

        if(m!=0) System.out.println(count);

    }
}
