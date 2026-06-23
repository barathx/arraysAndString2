package problemSolving2;
import java.util.*;
import java.util.Scanner;
public class threeSum {
    static List<List<Integer>> returnThreeSum(int nums[])
    {
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> triplet = new ArrayList<>();
        for(int i = 0 ; i < n-2; i++)
        {
            if(i > 0 && nums[i] == nums[i-1])
            {
                continue;
            }
            int left = i+1;
            int right = n-1;
            while(left < right)
            {
                int sum = nums[i] + nums[left] + nums[right];
                if(sum == 0)
                {
                    List<Integer> val = Arrays.asList(nums[i],nums[left],nums[right]);
                    Collections.sort(val);
                    triplet.add(val);
                    left++;
                    right--;
                    while(left < right && nums[left] == nums[left-1])
                    {
                        left++;
                    }
                    while(left < right && nums[right] == nums[right+1])
                    {
                        right--;
                    }
                }
                else if(sum < 0)
                {
                    left++;
                }
                else
                {
                    right--;
                }
            }
        }
        return triplet;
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
        System.out.println(returnThreeSum(nums));
    }
}
