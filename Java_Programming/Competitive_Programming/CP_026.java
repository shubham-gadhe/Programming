////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_026
//
//  Description       : Program to check whether the given year
//                      is a leap year or not using if-else
//                      statement.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 13/12/2026
//
//  Time Complexity   : O(1) - Uses a constant number of conditions
//
//  Space Complexity  : O(1) - Uses constant extra space
//
////////////////////////////////////////////////////////////////////

import java.util.Scanner;

class CP_026
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the year : ");
        int iYear = sobj.nextInt();

        if((iYear % 4 == 0 && iYear % 100 != 0) || (iYear % 400 == 0))
        {
            System.out.println(iYear + " is a leap year");
        }
        else
        {
            System.out.println(iYear + " is not a leap year");
        }

        sobj.close();
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Enter the year :
//  2024
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  2024 is a leap year
//
////////////////////////////////////////////////////////////////////