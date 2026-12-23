import java.util.Scanner;

public class Problem22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i =1 ; i<=2*n-1; i++){
            for(int j = 1; j<=2*n-1; j++){
                int top = i-1;
                int left = j-1;
                int right = 2*n - j - 1;
                int bottom = 2*n - i - 1;

                int nearest = Math.min(
                    Math.min(top, bottom),
                    Math.min(left, right)
                );

                int val = n - nearest;
                System.out.print(val+" ");     
                }

                System.out.println();
            }  
    }
}

