package problemSolving2;
import java.util.Scanner;
public class longestPalindrome {
    static int maxVal = 0;
    static int currentVal ;
    static String maxWord = "";
    static void returnLongestPalindrome(String s)
    {
        int left = 0;
        int right = s.length()-1;
        while(left < right)
        {
            if(s.charAt(left) != s.charAt(right))
            {
                return;
            }
            left++;
            right--;
        }
        currentVal = s.length();
        if(maxVal < currentVal)
        {
            maxVal = currentVal;
            maxWord = s;
        }
    }
    public static void main(String[] args)
    {
        Scanner rb = new Scanner(System.in);
        System.out.println("Enter the string :");
        String name = rb.nextLine();
        int n = name.length();
        for(int i = 0 ; i < n ; i++)
        {
            for(int j = i+1 ; j < n; j++)
            {
                String word = name.substring(i,j+1);
                returnLongestPalindrome(word);
            }
        }
        if(maxWord.equals(""))
        {
            System.out.println("No palindrome found");
        }
        else
        {
            System.out.println(maxWord);
        }
    }
}
