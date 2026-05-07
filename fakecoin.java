import java.util.*;

public class FakeCoin {

    static int findFake(int[] a, int l, int r) {

        if (l == r)
            return l;

        int n = r - l + 1;

        if (n == 2)
            return (a[l] < a[r]) ? l : r;

        int k = Math.max(1, n / 3);

        int m1 = l + k - 1;
        int m2 = Math.min(l + 2 * k - 1, r);

        int s1 = 0, s2 = 0;

        for (int i = l; i <= m1; i++)
            s1 += a[i];

        for (int i = m1 + 1; i <= m2; i++)
            s2 += a[i];

        if (s1 == s2)
            return findFake(a, m2 + 1, r);

        return (s1 < s2)
                ? findFake(a, l, m1)
                : findFake(a, m1 + 1, m2);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of coins: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter weights:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        boolean same = true;

        for (int i = 1; i < n; i++) {
            if (a[i] != a[0]) {
                same = false;
            }
        }

        if (same)
            System.out.println("No fake coin found");
        else
            System.out.println("Fake coin index: " + findFake(a, 0, n - 1));

        sc.close();
    }
}