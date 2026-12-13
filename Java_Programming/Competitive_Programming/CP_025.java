////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_025
//
//  Description       : Program to display the multiplication table
//                      of a given number using a for loop.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 13/12/2026
//
//  Time Complexity   : O(1) - Executes the loop 10 times
//
//  Space Complexity  : O(1) - Uses constant extra space
//
////////////////////////////////////////////////////////////////////

import java.util.Scanner;

class CP_025
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the first number : ");
        int iNo1 = sobj.nextInt();

        for(int i = 1; i <= 10; i++)
        {
            int iMul = iNo1 * i;

            System.out.println(iMul);
        }

        sobj.close();
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Enter the first number :
//  5
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  5
//  10
//  15
//  20
//  25
//  30
//  35
//  40
//  45
//  50
//
////////////////////////////////////////////////////////////////////