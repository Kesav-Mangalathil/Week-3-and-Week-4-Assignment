
public class Problem5 {
    static int linearSearch(String[] arr, String key) {
        int comparisons = 0;
        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i].equals(key)) {
                System.out.println("Linear comparisons: " + comparisons);
                return i;
            }
        }
        return -1;
    }

    static int binarySearch(String[] arr, String key) {
        int low = 0, high = arr.length - 1, comparisons = 0;

        while (low <= high) {
            comparisons++;
            int mid = (low + high) / 2;
            if (arr[mid].equals(key)) {
                System.out.println("Binary comparisons: " + comparisons);
                return mid;
            } else if (arr[mid].compareTo(key) < 0)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        String[] arr = {"accA", "accB", "accB", "accC"};

        System.out.println("Linear: " + linearSearch(arr, "accB"));
        System.out.println("Binary: " + binarySearch(arr, "accB"));
    }
}