package Strings;

import java.util.*;

public class DecodePattern {
        String str = "2a3bc4d";

        String result = "";

        for(int i = 0; i < str.length(); i++) {

            if(Character.isDigit(str.charAt(i))) {

                int num = str.charAt(i) - '0';

                char ch = str.charAt(i + 1);

                for(int j = 0; j < num; j++) {
                    result += ch;
                }

                i++;
            }
            else {
                result += str.charAt(i);
            }
        }

        System.out.println(result);
    }
}