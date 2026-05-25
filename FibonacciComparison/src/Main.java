import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc =
                new Scanner(System.in);

        System.out.println(
                "Enter Fibonacci number:"
        );

        int n =
                sc.nextInt();

        FibonacciComparison fib =
                new FibonacciComparison();

        // Recursive

        long startRecursive =
                System.nanoTime();

        int recursiveResult =
                fib.recursiveFibonacci(
                        n
                );

        long endRecursive =
                System.nanoTime();

        // Iterative

        long startIterative =
                System.nanoTime();

        int iterativeResult =
                fib.iterativeFibonacci(
                        n
                );

        long endIterative =
                System.nanoTime();

        System.out.println();

        System.out.println(
                "Recursive Result: "
                        + recursiveResult
        );

        System.out.println(
                "Recursive Time: "
                        +
                        (endRecursive
                                - startRecursive)
                        + " ns"
        );

        System.out.println();

        System.out.println(
                "Iterative Result: "
                        + iterativeResult
        );

        System.out.println(
                "Iterative Time: "
                        +
                        (endIterative
                                - startIterative)
                        + " ns"
        );

        sc.close();
    }
}