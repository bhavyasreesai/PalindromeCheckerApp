package Palindrome;
import java.util.Scanner;
public class UseCasePalindromeCheckerApp {

    public static void main(String[] args) {
        String input = " racecar ";
        PalindromeService Service = new PalindromeService();
        boolean result = Service.checkPalindrome(input);
        System.out.println("Input : " + input);
        System.out.println("IS PALINDROME? : " + result);
    }
}
class PalindromeService {
    public boolean checkPalindrome(String input) {
        int start = 0;
        int end = input.length() - 1;
        while ( start < end) {
            if(input.charAt(start) != input.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}