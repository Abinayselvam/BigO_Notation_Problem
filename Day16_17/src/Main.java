import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Scanner sc =
                new Scanner(System.in);

        System.out.println(
                "Enter dataset size:"
        );

        int size =
                sc.nextInt();

        int[] original =
                new int[size];

        Random random =
                new Random();

        for(int i = 0; i < size; i++) {

            original[i] =
                    random.nextInt(
                            100000
                    );
        }

        int[] bubble =
                Arrays.copyOf(
                        original,
                        original.length
                );

        int[] merge =
                Arrays.copyOf(
                        original,
                        original.length
                );

        int[] quick =
                Arrays.copyOf(
                        original,
                        original.length
                );

        SortingComparison sort =
                new SortingComparison();

        // Bubble Sort

        long startBubble =
                System.nanoTime();

        sort.bubbleSort(
                bubble
        );

        long endBubble =
                System.nanoTime();

        // Merge Sort

        long startMerge =
                System.nanoTime();

        sort.mergeSort(
                merge,
                0,
                merge.length - 1
        );

        long endMerge =
                System.nanoTime();

        // Quick Sort

        long startQuick =
                System.nanoTime();

        sort.quickSort(
                quick,
                0,
                quick.length - 1
        );

        long endQuick =
                System.nanoTime();

        System.out.println();

        System.out.println(
                "Bubble Sort Time: "
                        + (endBubble
                        - startBubble)
                        + " ns"
        );

        System.out.println(
                "Merge Sort Time: "
                        + (endMerge
                        - startMerge)
                        + " ns"
        );

        System.out.println(
                "Quick Sort Time: "
                        + (endQuick
                        - startQuick)
                        + " ns"
        );

        sc.close();
    }
}