package problemSolving2;
import java.util.Scanner;
public class validParenthesis {
    static boolean returnValidParenthesis(String s)
    {
        char stack[] = new char[s.length()];
        int top = 0;
        boolean valid = true;
        for(int i = 0 ; i < s.length() ; i++) {
            char ch = s.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                stack[top] = ch;
                top++;
            }
            else
            {
                if(top == 0)
                {
                    valid = false;
                    break;
                }
                else
                {
                    char topVal = stack[top-1];
                    top--;
                    if((ch == ')' && topVal != '(') || (ch == '}' && topVal != '{') || (ch == ']' && topVal != '['))
                    {
                        valid = false;
                        break;
                    }
                }
            }
        }
        if(top != 0)
        {
            valid = false;
        }
        return valid;
    }
    public static void main(String[] args)
    {
        Scanner rb = new Scanner(System.in);
        System.out.println("Enter the string : ");
        String s = rb.nextLine();
        System.out.println(returnValidParenthesis(s));
    }
}
