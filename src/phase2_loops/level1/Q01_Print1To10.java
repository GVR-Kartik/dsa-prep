package phase2_loops.level1;

import core.Problem;

public class Q01_Print1To10 implements Problem {

    @Override
    public String getTitle() {
        return "Print numbers from 1 to 10";
    }

    @Override
    public void solve() {
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
