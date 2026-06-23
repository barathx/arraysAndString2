package problemSolving2;
import java.util.Scanner;
import java.util.Collections;
import java.util.ArrayList;
public class searchInsertPosition {
    static int returnInsertPosition(int nums[],int target)
    {
        ArrayList<Integer> set = new ArrayList<>();
        for(Integer val : nums)
        {
            set.add(val);
        }
        int index = Collections.binarySearch(set,target);
        if(index >= 0)
        {
            return index;
        }
        else
        {
            return -(index+1);
        }
    }
    public static void main(String[] args)
    {
        Scanner rb = new Scanner(System.in);
        System.out.println("Enter the number of elements :");
        int n = rb.nextInt();
        int nums[] = new int[n];
        System.out.println("Enter the elements :");
        for(int i = 0 ; i < n ;i++)
        {
            nums[i] = rb.nextInt();
        }
        System.out.println("Enter the target elements :");
        int target = rb.nextInt();
        System.out.println(returnInsertPosition(nums,target));
    }
}
