////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_043
//
//  Description       : Program to print the Fibonacci series up to
//                      N terms.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(n) - Uses a single loop to generate the
//                      Fibonacci series.
//
//  Space Complexity  : O(1) - Uses a fixed number of variables.
//
////////////////////////////////////////////////////////////////////

import java.util.Scanner;

class program30
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        int i = 0, iNum = 0;
        int iFirst = 0, iSecond = 1, iNext = 0;

        System.out.println("Enter the Number of terms : ");
        iNum = sobj.nextInt();

        for(i = 1; i <= iNum; i++)
        {
            System.out.print(iFirst + " ");

            iNext = iFirst + iSecond;
            iFirst = iSecond;
            iSecond = iNext;
        }

        sobj.close();
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Enter the Number of terms :
//  7
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  0 1 1 2 3 5 8
//
////////////////////////////////////////////////////////////////////