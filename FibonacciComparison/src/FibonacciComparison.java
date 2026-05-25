public class FibonacciComparison {

    // Recursive Fibonacci

    public int recursiveFibonacci(
            int n) {

        if(n <= 1) {

            return n;
        }

        return recursiveFibonacci(
                n - 1
        )
                +
                recursiveFibonacci(
                        n - 2
                );
    }

    // Iterative Fibonacci

    public int iterativeFibonacci(
            int n) {

        if(n <= 1) {

            return n;
        }

        int a = 0;
        int b = 1;
        int sum = 0;

        for(int i = 2;
            i <= n;
            i++) {

            sum = a + b;

            a = b;

            b = sum;
        }

        return b;
    }
}