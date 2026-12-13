////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_029
//
//  Description       : Program to reverse the given array without
//                      using another array by swapping elements
//                      with a while loop.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 13/12/2026
//
//  Time Complexity   : O(n) - Where n is the number of elements
//
//  Space Complexity  : O(1) - Uses constant extra space
//
////////////////////////////////////////////////////////////////////

import java.util.Arrays;

class CP_029
{
    public static void main(String A[])
    {
        int Arr[] = {10, 20, 30, 40, 50};

        int left = 0;
        int right = Arr.length - 1;
        int temp = 0;

        while(left < right)
        {
            temp = Arr[left];
            Arr[left] = Arr[right];
            Arr[right] = temp;

            left++;
            right--;
        }

        System.out.println("Reversed Array is : " + Arrays.toString(Arr));
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Arr[] = {10, 20, 30, 40, 50}
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Reversed Array is : [50, 40, 30, 20, 10]
//
////////////////////////////////////////////////////////////////////