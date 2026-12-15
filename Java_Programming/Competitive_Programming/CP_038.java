////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_038
//
//  Description       : Program to print all even numbers from 1 to N.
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

class CP_038
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the Number : ");
        int iNo = sobj.nextInt();

        int i = 0;

        for(i = 1; i <= iNo; i++)
        {
            if(i % 2 == 0)
            {
                System.out.println(i);
            }
        }

        sobj.close();
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Enter the Number : 10
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  2
//  4
//  6
//  8
//  10
//
////////////////////////////////////////////////////////////////////