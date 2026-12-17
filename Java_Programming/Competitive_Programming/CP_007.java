////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_007
//
//  Description       : Program to display all even numbers from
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
    void printEvenNumbers(int n)
    {
        int iCnt = 0;

        for(iCnt = 1; iCnt <= n; iCnt++)
        {
            if(iCnt % 2 == 0)
            {
                System.out.println(iCnt);
            }
        }
    }
}

class CP_007
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.printEvenNumbers(20);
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
//  2
//  4
//  6
//  8
//  10
//  12
//  14
//  16
//  18
//  20
//
////////////////////////////////////////////////////////////////////
