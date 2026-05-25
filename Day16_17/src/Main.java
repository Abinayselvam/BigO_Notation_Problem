import java.util.Scanner;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Scanner sc =
                new Scanner(System.in);

        System.out.println(
                "Enter dataset size:"
        );

        int size =
                sc.nextInt();

        int[] data =
                new int[size];

        Random random =
                new Random();

        for(int i = 0; i < size; i++) {

            data[i] =
                    random.nextInt(
                            size * 10
                    );
        }

        System.out.println(
                "Enter target value:"
        );

        int target =
                sc.nextInt();

        SearchComparison search =
                new SearchComparison();

        // LINEAR SEARCH

        long startLinear =
                System.nanoTime();

        int linearResult =
                search.linearSearch(
                        data,
                        target
                );

        long endLinear =
                System.nanoTime();

        // BINARY SEARCH

        search.sortArray(data);

        long startBinary =
                System.nanoTime();

        int binaryResult =
                search.binarySearch(
                        data,
                        target
                );

        long endBinary =
                System.nanoTime();

        System.out.println();

        System.out.println(
                "Linear Search Index: "
                        + linearResult
        );

        System.out.println(
                "Linear Search Time: "
                        + (endLinear
                        - startLinear)
                        + " ns"
        );

        System.out.println();

        System.out.println(
                "Binary Search Index: "
                        + binaryResult
        );

        System.out.println(
                "Binary Search Time: "
                        + (endBinary
                        - startBinary)
                        + " ns"
        );

        sc.close();
    }
}