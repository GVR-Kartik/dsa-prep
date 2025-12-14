package registry;

import core.Problem;
import java.util.*;

import phase1_conditionals.level1.*;
import phase1_conditionals.level2.Q01_ValidTriangle;
import phase2_loops.level1.*;
import phase3_recursion.level1.*;
import phase4_arrays.level1.*;
import phase5_strings.level1.*;
import phase6_mixed.level1.*;

public class ProblemRegistry {

    public static final Map<Integer, Map<Integer, List<Problem>>> DATA = new HashMap<>();

    static {

        /* ===== PHASE 1: CONDITIONALS ===== */
        Map<Integer, List<Problem>> phase1 = new HashMap<>();
        phase1.put(1, Arrays.asList(
                new Q01_PositiveNegativeZero(),
                new Q02_EvenOdd()
        ));
        phase1.put(2, Arrays.asList(
                new Q01_ValidTriangle()
        ));
        DATA.put(1, phase1);

        /* ===== PHASE 2: LOOPS ===== */
        Map<Integer, List<Problem>> phase2 = new HashMap<>();
        phase2.put(1, Arrays.asList(
                new Q01_Print1To10()
        ));
        DATA.put(2, phase2);

        /* ===== PHASE 3: RECURSION ===== */
        Map<Integer, List<Problem>> phase3 = new HashMap<>();
        phase3.put(1, Arrays.asList(
                new Q01_Print1ToN()
        ));
        DATA.put(3, phase3);

        /* ===== PHASE 4: ARRAYS ===== */
        Map<Integer, List<Problem>> phase4 = new HashMap<>();
        phase4.put(1, Arrays.asList(
                new Q01_PrintArray()
        ));
        DATA.put(4, phase4);

        /* ===== PHASE 5: STRINGS ===== */
        Map<Integer, List<Problem>> phase5 = new HashMap<>();
        phase5.put(1, Arrays.asList(
                new Q01_StringLength()
        ));
        DATA.put(5, phase5);

        /* ===== PHASE 6: MIXED ===== */
        Map<Integer, List<Problem>> phase6 = new HashMap<>();
        phase6.put(1, Arrays.asList(
                new Q01_CheckPrime()
        ));
        DATA.put(6, phase6);
    }
}
