package Arrays;
// Find median of two sorted arrays

public class MedianOfArrays {

    public static void main(String[] args) {

        int a[] = {1, 12, 15, 26, 38};
        int b[] = {2, 13, 17, 30, 45};

        int n = a.length;

        int c[] = new int[n + n];

        int i = 0, j = 0, k = 0;

        // Merge arrays
        while (i < n && j < n) {

            if (a[i] < b[j]) {
                c[k] = a[i];
                i++;
            } else {
                c[k] = b[j];
                j++;
            }

            k++;
        }

        // Remaining elements
        while (i < n) {
            c[k] = a[i];
            i++;
            k++;
        }

        while (j < n) {
            c[k] = b[j];
            j++;
            k++;
        }

        // Find median
        int mid1 = c[(c.length / 2) - 1];
        int mid2 = c[c.length / 2];

        double median = (mid1 + mid2) / 2.0;

        System.out.println("Median = " + median);
    }
}