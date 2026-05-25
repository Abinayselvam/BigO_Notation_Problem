public class SortingComparison {

    // Bubble Sort
    public void bubbleSort(int[] arr) {

        int n = arr.length;

        for(int i = 0; i < n - 1; i++) {

            for(int j = 0; j < n - i - 1; j++) {

                if(arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Merge Sort

    public void mergeSort(
            int[] arr,
            int left,
            int right) {

        if(left < right) {

            int mid =
                    left +
                            (right - left) / 2;

            mergeSort(
                    arr,
                    left,
                    mid
            );

            mergeSort(
                    arr,
                    mid + 1,
                    right
            );

            merge(
                    arr,
                    left,
                    mid,
                    right
            );
        }
    }

    private void merge(
            int[] arr,
            int left,
            int mid,
            int right) {

        int n1 =
                mid - left + 1;

        int n2 =
                right - mid;

        int[] leftArr =
                new int[n1];

        int[] rightArr =
                new int[n2];

        for(int i = 0; i < n1; i++) {

            leftArr[i] =
                    arr[left + i];
        }

        for(int j = 0; j < n2; j++) {

            rightArr[j] =
                    arr[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while(i < n1 && j < n2) {

            if(leftArr[i]
                    <= rightArr[j]) {

                arr[k++] =
                        leftArr[i++];
            }
            else {

                arr[k++] =
                        rightArr[j++];
            }
        }

        while(i < n1) {

            arr[k++] =
                    leftArr[i++];
        }

        while(j < n2) {

            arr[k++] =
                    rightArr[j++];
        }
    }

    // Quick Sort

    public void quickSort(
            int[] arr,
            int low,
            int high) {

        if(low < high) {

            int pivot =
                    partition(
                            arr,
                            low,
                            high
                    );

            quickSort(
                    arr,
                    low,
                    pivot - 1
            );

            quickSort(
                    arr,
                    pivot + 1,
                    high
            );
        }
    }

    private int partition(
            int[] arr,
            int low,
            int high) {

        int pivot =
                arr[high];

        int i =
                low - 1;

        for(int j = low;
            j < high;
            j++) {

            if(arr[j] < pivot) {

                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}