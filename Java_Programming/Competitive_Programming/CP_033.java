////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_033
//
//  Description       : Program to check whether the given string
//                      is a palindrome or not by comparing
//                      characters from both ends.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 14/12/2026
//
//  Time Complexity   : O(n) - Where n is the length of the string
//
//  Space Complexity  : O(n) - For storing characters in a character array
//
////////////////////////////////////////////////////////////////////

import java.util.Scanner;

class CP_033
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the String : ");
        String str = sobj.nextLine();

        char [] chars = str.toCharArray();

        boolean isPalindrome = true;
        int left = 0;
        int right = chars.length - 1;

        while(left < right)
        {
            if(chars[left] != chars[right])
            {
                isPalindrome = false;
                break;
            }

            left++;
            right--;
        }

        if(isPalindrome)
        {
            System.out.println(str + " is a Palindrome");
        }
        else
        {
            System.out.println(str + " is not a Palindrome");
        }

        sobj.close();
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Enter the String : madam
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  madam is a Palindrome
//
////////////////////////////////////////////////////////////////////