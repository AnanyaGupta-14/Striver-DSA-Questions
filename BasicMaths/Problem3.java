

import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long b = 0;

        while(n > 0){
            long a = n % 10;
            b = b*10 + a;

            n = n / 10;
        }

        System.out.println(b);

    }
}
