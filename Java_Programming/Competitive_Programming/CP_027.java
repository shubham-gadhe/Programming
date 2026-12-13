////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_027
//
//  Description       : Program to check whether the given number
//                      is a palindrome number or not using a
//                      while loop.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 13/12/2026
//
//  Time Complexity   : O(d) - Where d is the number of digits
//
//  Space Complexity  : O(1) - Uses constant extra space
//
////////////////////////////////////////////////////////////////////

import java.util.Scanner;

class CP_027
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        int iNo = 0, iDigit = 0, iRev = 0, temp = 0;

        System.out.println("Enter the Number : ");
        iNo = sobj.nextInt();

        temp = iNo;

        while(iNo != 0)
        {
            iDigit = iNo % 10;

            iRev = (iRev * 10) + iDigit;

            iNo = iNo / 10;
        }

        if(iRev == temp)
        {
            System.out.println(temp + " is a Palindrome Number");
        }
        else
        {
            System.out.println(temp + " is not a Palindrome Number");
        }

        sobj.close();
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Enter the Number :
//  121
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  121 is a Palindrome Number
//
////////////////////////////////////////////////////////////////////