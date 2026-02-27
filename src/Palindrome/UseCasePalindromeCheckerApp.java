package Palindrome;

interface PalindromeStrategy{
    boolean check(String input);
}

class TwoPointerStrategy implements PalindromeStrategy{
    public boolean check(String input){
        int left=0;
        int right=input.length()-1;
        while(left<right){
            if(input.charAt(left)!=input.charAt(right)){return false;}
            left++;
            right--;
        }
        return true;
    }
}

public class UseCasePalindromeCheckerApp{
    public static void main(String[] args){
        PalindromeStrategy strategy=new TwoPointerStrategy();
        String input="level";
        long startTime=System.nanoTime();
        boolean result=strategy.check(input);
        long endTime=System.nanoTime();
        long executionTime=endTime-startTime;
        System.out.println("input : "+input);
        System.out.println("is palindrome? : "+result);
        System.out.println("execution time : "+executionTime+" ns");
    }
}