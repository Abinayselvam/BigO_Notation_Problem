import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc =
                new Scanner(System.in);

        System.out.println(
                "Enter number of operations:"
        );

        int count =
                sc.nextInt();

        StringComparison compare =
                new StringComparison();

        // STRING

        long startString =
                System.nanoTime();

        compare.testString(
                count
        );

        long endString =
                System.nanoTime();

        // STRINGBUILDER

        long startBuilder =
                System.nanoTime();

        compare.testStringBuilder(
                count
        );

        long endBuilder =
                System.nanoTime();

        // STRINGBUFFER

        long startBuffer =
                System.nanoTime();

        compare.testStringBuffer(
                count
        );

        long endBuffer =
                System.nanoTime();

        System.out.println();

        System.out.println(
                "String Time: "
                        + (endString
                        - startString)
                        + " ns"
        );

        System.out.println(
                "StringBuilder Time: "
                        + (endBuilder
                        - startBuilder)
                        + " ns"
        );

        System.out.println(
                "StringBuffer Time: "
                        + (endBuffer
                        - startBuffer)
                        + " ns"
        );

        sc.close();
    }
}