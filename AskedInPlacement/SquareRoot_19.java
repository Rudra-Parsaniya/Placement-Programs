import java.util.*;

public class SquareRoot_19 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int x = sc.nextInt();

        if(x == 0 || x == 1) {

            System.out.println(
                    "Square Root = " + x);
            return;
        }

        int low = 1;
        int high = x;

        int answer = 0;

        while(low <= high) {

            int mid = low + (high - low) / 2;

            long square = (long)mid * mid;

            if(square == x) {

                answer = mid;
                break;
            }
            else if(square < x) {

                answer = mid;
                low = mid + 1;
            }
            else {

                high = mid - 1;
            }
        }

        System.out.println(
                "Square Root = " + answer);

        sc.close();
    }
}