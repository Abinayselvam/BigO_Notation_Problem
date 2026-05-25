import java.io.*;

public class FileReadingComparison {

    // FileReader

    public void readUsingFileReader(
            String filePath)
            throws IOException {

        FileReader reader =
                new FileReader(
                        filePath
                );

        while(reader.read() != -1) {

        }

        reader.close();
    }

    // InputStreamReader

    public void readUsingInputStreamReader(
            String filePath)
            throws IOException {

        InputStreamReader reader =
                new InputStreamReader(
                        new FileInputStream(
                                filePath
                        )
                );

        while(reader.read() != -1) {

        }

        reader.close();
    }
}