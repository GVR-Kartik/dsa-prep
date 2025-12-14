package phase6_mixed.level1;

import core.Problem;
import java.util.Scanner;

public class Q01_CheckPrime implements Problem {

    @Override
    public String getTitle() {
        return "Check if a number is Prime";
    }

    @Override
    public void solve() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();

        if (n <= 1) {
            System.out.println("Not Prime");
            return;
        }

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                System.out.println("Not Prime");
                return;
            }
        }
        System.out.println("Prime");
    }
}
