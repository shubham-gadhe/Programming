////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_022
//
//  Description       : Program to reverse the given string
//                      using a character array and while loop.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 12/12/2026
//
//  Time Complexity   : O(n) - Where n is the length of the string
//
//  Space Complexity  : O(n) - For storing characters in a character array
//
////////////////////////////////////////////////////////////////////

import java.util.Scanner;

class CP_022
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the String : ");
        String str = sobj.nextLine();

        char[] chars = str.toCharArray();

        int left = 0;
        int right = chars.length - 1;

        while(left < right)
        {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;

            left++;
            right--;
        }

        System.out.println("Reversed String is : " + new String(chars));

        sobj.close();
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Enter the String : India
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Reversed String is : aidnI
//
////////////////////////////////////////////////////////////////////
