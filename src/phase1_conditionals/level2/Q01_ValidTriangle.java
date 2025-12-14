package phase1_conditionals.level2;

import core.Problem;
import java.util.Scanner;

public class Q01_ValidTriangle implements Problem {

    @Override
    public String getTitle() {
        return "Check if three sides form a valid triangle";
    }

    @Override
    public void solve() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side a: ");
        int a = sc.nextInt();

        System.out.print("Enter side b: ");
        int b = sc.nextInt();

        System.out.print("Enter side c: ");
        int c = sc.nextInt();

        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("Valid Triangle");
        } else {
            System.out.println("Not a Valid Triangle");
        }
    }
}
