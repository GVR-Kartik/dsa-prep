import registry.ProblemRegistry;
import core.Problem;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // -------- Phase Selection --------
        System.out.println("===== PRE DSA LOGIC BUILDER =====");
        System.out.println("Select Phase:");

        for (int phase : ProblemRegistry.DATA.keySet()) {
            System.out.println(phase + ". Phase " + phase);
        }

        int phaseChoice = sc.nextInt();
        Map<Integer, List<Problem>> levels =
                ProblemRegistry.DATA.get(phaseChoice);

        if (levels == null || levels.isEmpty()) {
            System.out.println("No levels found for this phase.");
            return;
        }

        // -------- Level Selection --------
        System.out.println("\nSelect Level:");
        for (int level : levels.keySet()) {
            System.out.println(level + ". Level " + level);
        }

        int levelChoice = sc.nextInt();
        List<Problem> problems = levels.get(levelChoice);

        if (problems == null || problems.isEmpty()) {
            System.out.println("No problems found for this level.");
            return;
        }

        // -------- Question Selection --------
        System.out.println("\nSelect Question:");
        for (int i = 0; i < problems.size(); i++) {
            System.out.println((i + 1) + ". " + problems.get(i).getTitle());
        }

        int questionChoice = sc.nextInt();

        if (questionChoice < 1 || questionChoice > problems.size()) {
            System.out.println("Invalid question number.");
            return;
        }

        System.out.println("\n--- Running Problem ---");
        problems.get(questionChoice - 1).solve();
    }
}
