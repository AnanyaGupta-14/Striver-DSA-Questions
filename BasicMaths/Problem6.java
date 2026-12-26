import java.util.Scanner;

public class Problem6 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();

        int a = factorial(n);
        System.out.println(a);
    }

    public static int factorial(int n) {
        int fact = 1;
        for(int i=2; i<=n; i++){
            fact  = fact*i;
        }
        return fact;
    }
}
