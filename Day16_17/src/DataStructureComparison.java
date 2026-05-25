import java.util.HashSet;
import java.util.TreeSet;

public class DataStructureComparison {

    // Array Search

    public boolean searchArray(
            int[] arr,
            int target) {

        for(int value : arr) {

            if(value == target) {

                return true;
            }
        }

        return false;
    }

    // HashSet Search

    public boolean searchHashSet(
            HashSet<Integer> set,
            int target) {

        return set.contains(
                target
        );
    }

    // TreeSet Search

    public boolean searchTreeSet(
            TreeSet<Integer> set,
            int target) {

        return set.contains(
                target
        );
    }
}