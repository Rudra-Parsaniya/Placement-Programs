import java.util.*;

public class RepeatedNumber_16 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter Elements:");

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashSet<Integer> set = new HashSet<>();

        int duplicate = -1;

        for(int num : arr) {

            if(set.contains(num)) {

                duplicate = num;
                break;
            }

            set.add(num);
        }

        System.out.println(
                "Repeated Number = " + duplicate);

        sc.close();
    }
}