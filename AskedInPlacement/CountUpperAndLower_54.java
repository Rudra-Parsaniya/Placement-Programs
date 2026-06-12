import java.util.*;

public class CountUpperAndLower_54 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter String: ");
        String str = sc.nextLine();

        int upperCount = 0;
        int lowerCount = 0;

        for(char ch : str.toCharArray()) {

            if(Character.isUpperCase(ch)) {
                upperCount++;
            }
            else if(Character.isLowerCase(ch)) {
                lowerCount++;
            }
        }

        System.out.println("Lower Case Characters = " + lowerCount);
        System.out.println("Upper Case Characters = " + upperCount);

        sc.close();
    }
}