package Strings;

public class WCWRPattern {

    public static void main(String[] args) {

        String str = "abba";

        int n = str.length();

        boolean valid = true;

        for(int i = 0; i < n / 2; i++) {

            if(str.charAt(i) != str.charAt(n - i - 1)) {
                valid = false;
                break;
            }
        }

        if(valid)
            System.out.println("Pattern Matched");
        else
            System.out.println("Pattern Not Matched");
    }
}