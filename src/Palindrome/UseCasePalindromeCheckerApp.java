package Palindrome;
import java.util.LinkedList;
public class UseCasePalindromeCheckerApp {
    public static void main(String[] args) {
String input = "level";
LinkedList<Character> List = new LinkedList<>();
for (char ch : input.toCharArray()) {
    List.add(ch);
}
boolean isPalindrome = true;
while (List.size()>1){
    char first = List.removeFirst();
    char last = List.removeLast();
    if (first != last){
        isPalindrome = false;
        break;
    }
}
        System.out.println("Input = " + input);
        System.out.println("Is palindrome? = " + isPalindrome);
    }
}
