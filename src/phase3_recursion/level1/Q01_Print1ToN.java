package phase3_recursion.level1;

import core.Problem;
import java.util.Scanner;

public class Q01_Print1ToN implements Problem {

    @Override
    public String getTitle() {
        return "Print numbers from 1 to N using recursion";
    }

    @Override
    public void solve() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        print(1, n);
    }

    private void print(int curr, int n) {
        if (curr > n) return;
        System.out.print(curr + " ");
        print(curr + 1, n);
    }
}
