import java.util.Stack;
import java.util.Scanner;

public class PalindromeChecker {

    public static void main(String[]args) {
        Stack<Character> charStack = new Stack<>();
        StringBuilder sb = new StringBuilder();

        Scanner scanner = new Scanner(System.in);

        String word = scanner.nextLine();

        char [] chars = word.toCharArray();
        for (char aChar : chars) {
            charStack.push(aChar);
        }

        while (!charStack.empty()) {
            sb.append(charStack.pop());
        }
        String reversedString = sb.toString();
        String origString = sb.reverse().toString();

        if(origString.equals(reversedString)){
            System.out.println("This word is a palindrome: " + origString);
        }else{
            System.out.println("This word is not a palindrome: " + origString);
            System.out.println("Reversed: " + reversedString);
        }


    }


}
