package phase4_arrays.level1;

import core.Problem;
import java.util.Scanner;

public class Q01_PrintArray implements Problem {

    @Override
    public String getTitle() {
        return "Input N elements and print the array";
    }

    @Override
    public void solve() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        System.out.println("Enter Elements of array: ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}
