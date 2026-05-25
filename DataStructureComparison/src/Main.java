import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.TreeSet;

public class Main {

    public static void main(String[] args) {

        Scanner sc =
                new Scanner(System.in);

        System.out.println(
                "Enter dataset size:"
        );

        int size =
                sc.nextInt();

        int[] array =
                new int[size];

        HashSet<Integer> hashSet =
                new HashSet<>();

        TreeSet<Integer> treeSet =
                new TreeSet<>();

        Random random =
                new Random();

        for(int i = 0;
            i < size;
            i++) {

            int value =
                    random.nextInt(
                            size * 10
                    );

            array[i] = value;

            hashSet.add(
                    value
            );

            treeSet.add(
                    value
            );
        }

        System.out.println(
                "Enter target:"
        );

        int target =
                sc.nextInt();

        DataStructureComparison compare =
                new DataStructureComparison();

        // ARRAY

        long startArray =
                System.nanoTime();

        boolean arrayResult =
                compare.searchArray(
                        array,
                        target
                );

        long endArray =
                System.nanoTime();

        // HASHSET

        long startHash =
                System.nanoTime();

        boolean hashResult =
                compare.searchHashSet(
                        hashSet,
                        target
                );

        long endHash =
                System.nanoTime();

        // TREESET

        long startTree =
                System.nanoTime();

        boolean treeResult =
                compare.searchTreeSet(
                        treeSet,
                        target
                );

        long endTree =
                System.nanoTime();

        System.out.println();

        System.out.println(
                "Array Search: "
                        + arrayResult
        );

        System.out.println(
                "Array Time: "
                        + (endArray
                        - startArray)
                        + " ns"
        );

        System.out.println();

        System.out.println(
                "HashSet Search: "
                        + hashResult
        );

        System.out.println(
                "HashSet Time: "
                        + (endHash
                        - startHash)
                        + " ns"
        );

        System.out.println();

        System.out.println(
                "TreeSet Search: "
                        + treeResult
        );

        System.out.println(
                "TreeSet Time: "
                        + (endTree
                        - startTree)
                        + " ns"
        );

        sc.close();
    }
}