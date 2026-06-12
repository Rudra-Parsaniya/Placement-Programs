package Strings;

import java.util.Scanner;

public class BuildingSelection {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary string: ");
        String s = sc.nextLine();

        long count0 = 0;
        long count1 = 0;

        long result = 0;

        for (char ch : s.toCharArray()) {

            if (ch == '0') {
                result += count1;
                count0++;
            } 
            else {
                result += count0;
                count1++;
            }
        }

        System.out.println("Result = " + result);

        sc.close();
    }
}