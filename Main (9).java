public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 3, 3, 3, 4, 4, 5};
        int i = 0;

        for (int j = 1; j < arr.length; j++) {
            if (arr[i] != arr[j]) {
                i++;
                arr[i] = arr[j];
            }
        }

        int unique_count = i + 1;

        for (int k = 0; k < unique_count; k++) {
            System.out.print(arr[k] + " ");
        }
    }
}
