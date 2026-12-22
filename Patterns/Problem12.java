import java.util.Scanner;

public class Problem12 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int m= n;

        for(int i=1; i<=n; i++){
            for(int j=1; j<=i;j++) System.out.print(j+" ");
            for(int k=1; k<=2*m-2; k++) System.out.print("  ");
            for(int l=i; l>=1; l--) System.out.print(l+" ");
            System.out.println();
            m--;
        }
    }
}
