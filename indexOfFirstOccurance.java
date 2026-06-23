package problemSolving2;
import java.util.Scanner;
public class indexOfFirstOccurance {
    static int returnIndexOfFirstOccurance(String haystack,String needle)
    {
        int len =needle.length();
        int length = len;
        StringBuffer currentWindow = new StringBuffer(haystack.substring(0,len));
        if(currentWindow.toString().equals(needle))
        {
            return 0;
        }
        else
        {
            currentWindow.delete(0,len);
            for(int i = len ; i < haystack.length() ; i++)
            {
                length++;
                currentWindow = new StringBuffer(haystack.substring((i-len)+1,length));
                if(currentWindow.toString().equals(needle))
                {
                    return (i-len)+1;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args)
    {
        Scanner rb = new Scanner(System.in);
        System.out.println("Enter the main string :");
        String haystack = rb.nextLine();
        System.out.println("Enter the substring :");
        String needle = rb.nextLine();
        System.out.println(returnIndexOfFirstOccurance(haystack,needle));
    }
}
