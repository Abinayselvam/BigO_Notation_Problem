import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args)
            throws IOException {

        Scanner sc =
                new Scanner(System.in);

        System.out.println(
                "Enter file path:"
        );

        String filePath =
                sc.nextLine();

        FileReadingComparison compare =
                new FileReadingComparison();

        // FileReader

        long startFileReader =
                System.nanoTime();

        compare.readUsingFileReader(
                filePath
        );

        long endFileReader =
                System.nanoTime();

        // InputStreamReader

        long startInput =
                System.nanoTime();

        compare.readUsingInputStreamReader(
                filePath
        );

        long endInput =
                System.nanoTime();

        System.out.println();

        System.out.println(
                "FileReader Time: "
                        + (endFileReader
                        - startFileReader)
                        + " ns"
        );

        System.out.println(
                "InputStreamReader Time: "
                        + (endInput
                        - startInput)
                        + " ns"
        );

        sc.close();
    }
}