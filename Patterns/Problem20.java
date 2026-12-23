import java.util.Scanner;

public class Problem20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=n-1; i>=1; i--){
            for(int j=n-i; j>=1; j--){
                System.out.print("* ");
            }

            for(int k=2*i-1; k>=1; k--){
                System.out.print("  ");
            }

            for(int l=n-i; l>=1; l--){
                System.out.print("* ");
            }
            System.out.println();
        }

        for(int i=1; i<=2*n-1; i++){
            System.out.print("* ");
        }
        System.out.println();

        for(int i=1; i<=n; i++){
            for(int k=1; k<=n-i; k++){
                System.out.print("* ");
            }

            for(int j=1; j<=2*i-1; j++){
                System.out.print("  ");
            }

            for(int l=1; l<=n-i; l++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
