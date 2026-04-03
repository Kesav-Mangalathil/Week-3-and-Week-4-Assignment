
public class Problem6 {
    static int floor(int[] arr, int target) {
        int res = -1;
        for (int x : arr)
            if (x <= target) res = x;
        return res;
    }

    static int ceiling(int[] arr, int target) {
        for (int x : arr)
            if (x >= target) return x;
        return -1;
    }

    static int binaryInsert(int[] arr, int target) {
        int low = 0, high = arr.length;

        while (low < high) {
            int mid = (low + high) / 2;
            if (arr[mid] < target) low = mid + 1;
            else high = mid;
        }
        return low;
    }

    public static void main(String[] args) {
        int[] arr = {10, 25, 50, 100};

        System.out.println("Floor: " + floor(arr, 30));
        System.out.println("Ceiling: " + ceiling(arr, 30));
        System.out.println("Insert Position: " + binaryInsert(arr, 30));
    }
}