////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_040
//
//  Description       : Program to check whether a given number
//                      is a Prime Number.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 15/12/2026
//
//  Time Complexity   : O(n) - Checks divisibility up to N / 2.
//
//  Space Complexity  : O(1) - Uses a constant amount of extra space.
//
////////////////////////////////////////////////////////////////////

import java.util.Scanner;

class CP_040
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        int iNo = 0, i = 0;
        boolean bFlag = true;

        System.out.println("Enter the Number : ");
        iNo = sobj.nextInt();

        if(iNo <= 1)
        {
            bFlag = false;
        }
        else
        {
            for(i = 2; i <= iNo / 2; i++)
            {
                if(iNo % i == 0)
                {
                    bFlag = false;
                    break;
                }
            }
        }

        if(bFlag)
        {
            System.out.println(iNo + " is a prime Number");
        }
        else
        {
            System.out.println(iNo + " is not a prime Number");
        }

        sobj.close();
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Enter the Number : 7
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  7 is a prime Number
//
////////////////////////////////////////////////////////////////////