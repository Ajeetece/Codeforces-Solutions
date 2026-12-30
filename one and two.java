import java.util.*;
public class cfseven{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int totalTwos = 0;
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                if (a[i] == 2) {
                    totalTwos++;
                }
            }
            int leftTwos = 0;
            int ans = -1;
            for (int k = 1; k < n; k++) {
                if (a[k - 1] == 2) {
                    leftTwos++;
                }
                int rightTwos = totalTwos - leftTwos;
                if (leftTwos == rightTwos) {
                    ans = k;
                    break;
                }
            }
            System.out.println(ans);
        }
        sc.close();
    }
}
