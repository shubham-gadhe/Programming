////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_016
//
//  Description       : Program to calculate the sum of all even
//                      numbers from 1 up to a given number.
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
    void SumEvenNumbers(int iNum)
    {
        int iCnt = 0, iSum = 0;

        for(iCnt = 1; iCnt <= iNum; iCnt++)
        {
            if(iCnt % 2 == 0)
            {
                iSum = iSum + iCnt;
            }
        }

        System.out.println("Sum of all Even Numbers is : " + iSum);
    }
}

class CP_016
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.SumEvenNumbers(10);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Number = 10
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Sum of all Even Numbers is : 30
//
////////////////////////////////////////////////////////////////////
