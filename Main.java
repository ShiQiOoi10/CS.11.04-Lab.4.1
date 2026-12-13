import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        System.out.println(parenthesesCheck("()"));
        System.out.println(parenthesesCheck(")(()))"));
        System.out.println(parenthesesCheck("("));
        System.out.println(parenthesesCheck("(())((()())())"));

        System.out.println(reverseInteger(1234));
        System.out.println(reverseInteger(2468));
        System.out.println(reverseInteger(7771));

        System.out.println(encryptThis("Hello good day"));
        System.out.println(encryptThis("Ready set go"));

        System.out.println(decipherThis("72olle 103doo 100ya"));
        System.out.println(decipherThis("82yade 115te 103o"));
    }


    // 1. parenthesesCheck
    public static boolean parenthesesCheck(String s) {
        int balance = 0;
        for (int i = 0; i < s.length(); i++){
            if (s.charAt(i) == '('){
                balance++;
            }
            else if (s.charAt(i) == ')'){
                balance--;
            }
            if (balance < 0) {
                return false;
            }
        }
        return balance == 0;
    }

    // 2. reverseInteger
    public static String reverseInteger(int n) {
        String str = Integer.toString(n);
        return new StringBuilder(str).reverse().toString();
    }


    // 3. encryptThis
    public static String encryptThis(String input) {
        String result = "";

        for (String word : input.split(" ")) {
            int code = (int) word.charAt(0);
            if (word.length() == 1) {
                result += code + " ";
            }
            else if (word.length() == 2) {
                result += code + "" + word.charAt(1) + " ";
            }
            else {
                char second = word.charAt(1);
                char last = word.charAt(word.length() - 1);
                String middle = word.substring(2, word.length() - 1);
                result += code + "" + last + middle + second + " ";
            }
        }

        return result.trim();
    }


    // 4. decipherThis
    public static String decipherThis(String input) {
        String result = "";

        for (String word : input.split(" ")) {
            String digits = word.replaceAll("[^0-9]", "");
            char first = (char) Integer.parseInt(digits);
            word = word.substring(digits.length());
            if (word.length() == 0) {
                result += first + " ";
            }
            else if (word.length() == 1) {
                result += first + "" + word.charAt(0) + " ";
            }
            else {
                char second = word.charAt(0);
                char last = word.charAt(word.length() - 1);
                String middle = word.substring(1, word.length() - 1);
                result += first + "" + last + middle + second + " ";
            }
        }

        return result.trim();

    }

}
