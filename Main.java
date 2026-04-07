import Daily.day7Array.Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


//        1 - Write a Java method to find the smallest number among three numbers.
//                Test Data:
//        Input the first number: 25
//        Input the Second number: 37
//        Input the third number: 29
//        Expected Output:
//        The smallest value is 25.0
        System.out.println(findSmallest(2,4,1));

//        2 - Write a Java method that check if the entered number is negative or
//        positive or zero.
        System.out.println(positiveOrNegative(0));

//        3 - Write a Java method to check whether a string is a valid password.
//        Password rules:
//        A password must have at least ten characters. A password consists of only letters and digits. A password must contain at least two digits.
//        Expected Output:
//        1. A password must have at least eight characters.
//        2. A password consists of only letters and digits.
//        3. A password must contain at least two digits
//        Input a password (You are agreeing to the above Terms and Conditions.):
//        abcd1234
//        Password is valid: abcd1234
//        System.out.println(passwordCheck("adbdffd4"));

    }
    public static int findSmallest(int n1,int n2,int n3){
        int smallest=n1;
        if (n2<smallest)
            smallest=n2;
        if(n3<smallest)
            smallest=n3;
        return smallest;
    }
    public static String positiveOrNegative(int n1){
        if(n1==0)
            return "Zero";
        else if (n1>0)
            return "Positive";
        else return "Negative";
    }

    public static Boolean passwordCheck(String password){
//    A password must have at least eight characters.
        boolean valid=true;
        if (password.length()<8){
            System.out.println("week password, its should be 8 or more charecter");
            valid= false;
        }
        int countLetters=0;
        int countNumber=0;
        for (int i = 0; i < password.length(); i++) {
            if(Character.isLetter(password.charAt(i)))
                countLetters++;
            if(Character.isDigit(password.charAt(i)))
                countNumber++;
            if (!Character.isLetterOrDigit(password.charAt(i))||password.charAt(i)==' ') {
                System.out.println("your password not valid it is conatin symbol or whitespaces");
                valid = false;
                return valid;
            }
        }
        if (countLetters<1) {
            System.out.println("your password should have letters");
            valid= false;
        }
        if(countNumber<2){
            System.out.println("Your password should contain two digits ");
            valid= false;
        }
        return valid;
    }

}
