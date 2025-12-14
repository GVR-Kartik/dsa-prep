package phase1_conditionals.level1;

import core.Problem;
import java.util.Scanner;

public class Q01_PositiveNegativeZero implements Problem {

    @Override
    public String getTitle() {
        return "Check if number is Positive, Negative or Zero";
    }

    @Override
    public void solve() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();

        if (n > 0) System.out.println("Positive");
        else if (n < 0) System.out.println("Negative");
        else System.out.println("Zero");
    }
}
