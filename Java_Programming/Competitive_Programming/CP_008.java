////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_008
//
//  Description       : Program to display all odd numbers from
//                      1 up to a given number.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(n) - Iterates from 1 to N.
//
//  Space Complexity  : O(1) - Uses a constant amount of extra space.
//
////////////////////////////////////////////////////////////////////

class Logic
{
    void printOddNumbers(int n)
    {
        int iCnt = 0;

        for(iCnt = 1; iCnt <= n; iCnt++)
        {
            if(iCnt % 2 != 0)
            {
                System.out.println(iCnt);
            }
        }
    }
}

class CP_008
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.printOddNumbers(20);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Number = 20
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  1
//  3
//  5
//  7
//  9
//  11
//  13
//  15
//  17
//  19
//
////////////////////////////////////////////////////////////////////
