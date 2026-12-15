////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_039
//
//  Description       : Program to find the factorial of a given
//                      number using a loop.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 15/12/2026
//
//  Time Complexity   : O(n) - Iterates from 1 to N.
//
//  Space Complexity  : O(1) - Uses a constant amount of extra space.
//
////////////////////////////////////////////////////////////////////

import java.util.Scanner;

class CP_039
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        int iNo = 0, i = 0;
        long iFact = 1;

        System.out.println("Enter the Number : ");
        iNo = sobj.nextInt();

        for(i = 1; i <= iNo; i++)
        {
            iFact = iFact * i;
        }

        System.out.println("Factorial of a Number is : " + iFact);

        sobj.close();
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Enter the Number : 5
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Factorial of a Number is : 120
//
////////////////////////////////////////////////////////////////////