import java.util.Scanner;

public class Problem1 {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        n = Math.abs(n);
        int m = n;

        if(n==0){
            System.out.println("1");
        }

        while (n>0) {
            n = n / 10;
            count++;
        }

        if(m!=0){
            System.out.println(count);
        }
    }
}
