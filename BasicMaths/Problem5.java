
import java.util.Scanner;

public class Problem5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int max = Integer.MIN_VALUE;

        while(n != 0){
            int a = n % 10;
            n = n/ 10;

            if(a> max) max =a;
        }

        System.out.println(max);
    }
}
