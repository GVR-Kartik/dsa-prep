package phase1_conditionals.level1;

import core.Problem;
import java.util.Scanner;

public class Q02_EvenOdd implements Problem {

    @Override
    public String getTitle() {
        return "Check if number is Even or Odd";
    }

    @Override
    public void solve() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        System.out.println(n % 2 == 0 ? "Even" : "Odd");
    }
}
