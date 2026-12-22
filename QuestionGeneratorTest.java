// Simple checks for the BODMAS solving in QuestionGenerator.
// Run with: javac QuestionGenerator.java QuestionGeneratorTest.java
//           java QuestionGeneratorTest
public class QuestionGeneratorTest {
    public static void main(String[] args) {
        QuestionGenerator g = new QuestionGenerator();

        check(g, new int[]{2, 3, 4}, new char[]{'+', '*'}, 14);   // 2 + 3*4
        check(g, new int[]{10, 2, 3}, new char[]{'-', '*'}, 4);   // 10 - 2*3
        check(g, new int[]{12, 3, 2}, new char[]{'/', '+'}, 6);   // 12/3 + 2
        check(g, new int[]{5, 5, 5, 5}, new char[]{'+', '+', '+'}, 20);
        check(g, new int[]{8, 4, 2}, new char[]{'/', '/'}, 1);    // 8/4/2

        System.out.println("All QuestionGenerator checks passed.");
    }

    static void check(QuestionGenerator g, int[] nums, char[] ops, double expected) {
        double got = g.solve(nums, ops);
        if (got != expected) {
            throw new AssertionError("expected " + expected + " but got " + got);
        }
    }
}
