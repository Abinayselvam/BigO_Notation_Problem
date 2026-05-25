public class StringComparison {

    // String Concatenation

    public void testString(int count) {

        String result = "";

        for(int i = 0; i < count; i++) {

            result += "Java";
        }
    }

    // StringBuilder

    public void testStringBuilder(
            int count) {

        StringBuilder builder =
                new StringBuilder();

        for(int i = 0; i < count; i++) {

            builder.append(
                    "Java"
            );
        }
    }

    // StringBuffer

    public void testStringBuffer(
            int count) {

        StringBuffer buffer =
                new StringBuffer();

        for(int i = 0; i < count; i++) {

            buffer.append(
                    "Java"
            );
        }
    }
}