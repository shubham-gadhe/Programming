////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_028
//
//  Description       : Program to check whether the given number
//                      is an Armstrong number or not using a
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

class CP_028
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        int iNo = 0, iDigit = 0, iCube = 0, iAdd = 0, temp = 0;

        System.out.println("Enter the Number : ");
        iNo = sobj.nextInt();

        temp = iNo;

        while(iNo != 0)
        {
            iDigit = iNo % 10;

            iCube = iDigit * iDigit * iDigit;

            iAdd = iAdd + iCube;

            iNo = iNo / 10;
        }

        if(iAdd == temp)
        {
            System.out.println(temp + " is a ArmStrong Number");
        }
        else
        {
            System.out.println(temp + " is not a ArmStrong Number");
        }

        sobj.close();
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Enter the Number :
//  153
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  153 is a ArmStrong Number
//
////////////////////////////////////////////////////////////////////