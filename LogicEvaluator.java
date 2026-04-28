import java.util.Scanner;

public class LogicEvaluator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to the Logic Calculator!");

        System.out.print("Enter A (true or false): ");
        boolean A = input.nextBoolean();

        System.out.print("Enter B (true or false): ");
        boolean B = input.nextBoolean();

        System.out.println("\nResults:");
        System.out.println("A AND B = " + (A && B));
        System.out.println("A OR B = " + (A || B));
        System.out.println("NOT A = " + (!A));
        System.out.println("NOT B = " + (!B));
        System.out.println("A IF THEN B = " + (!A || B));
        System.out.println("A IF AND ONLY IF B = " + (A == B));

        System.out.println("\nTruth Table:");
        System.out.println("A\tB\tAND\tOR\tNOT A\tNOT B\tIF THEN\tIF");

        boolean[] values = {true, false};

        for (boolean x : values) {
            for (boolean y : values) {
                System.out.println(
                    x + "\t" +
                    y + "\t" +
                    (x && y) + "\t" +
                    (x || y) + "\t" +
                    (!x) + "\t" +
                    (!y) + "\t" +
                    (!x || y) + "\t" +
                    (x == y)
                );
            }
        }

        input.close();
    }
}