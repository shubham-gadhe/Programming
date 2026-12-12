////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_021
//
//  Description       : Program to reverse the given integer number
//                      using a while loop.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 12/12/2026
//
//  Time Complexity   : O(d) - Where d is the number of digits
//
//  Space Complexity  : O(1) - Uses constant extra space
//
////////////////////////////////////////////////////////////////////

import java.util.Scanner;

class CP_021
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        int iNo = 0, iRev = 0, iDigit = 0;

        System.out.println("Enter the Number : ");
        iNo = sobj.nextInt();

        while(iNo != 0)
        {
            iDigit = iNo % 10; 

            iRev = (iRev * 10) + iDigit;

            iNo = iNo / 10; 
        }

        System.out.println("Reversed Number is : " + iRev);

        sobj.close();
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Enter the Number :
//  184
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Reversed Number is : 481
//
////////////////////////////////////////////////////////////////////