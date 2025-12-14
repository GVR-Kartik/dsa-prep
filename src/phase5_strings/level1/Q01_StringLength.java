package phase5_strings.level1;

import core.Problem;
import java.util.Scanner;

public class Q01_StringLength implements Problem {

    @Override
    public String getTitle() {
        return "Find length of a string";
    }

    @Override
    public void solve() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String s = sc.nextLine();
        System.out.println("Length: " + s.length());
    }
}
