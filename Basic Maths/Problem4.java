import java.util.Scanner;

public class Problem4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int b = 0;
        int m = n;

        while(n !=0){
            int a = n % 10;
            n = n / 10;
            b = b*10 + a;
        }

        if(m == b) System.out.println(true);
        else System.out.println(false);
    }
}
