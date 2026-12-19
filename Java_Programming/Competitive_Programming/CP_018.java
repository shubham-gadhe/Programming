////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_018
//
//  Description       : Program to check whether a given number
//                      is a Perfect Number or not.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(n) - Checks all possible divisors up to N / 2.
//
//  Space Complexity  : O(1) - Uses a constant amount of extra space.
//
////////////////////////////////////////////////////////////////////

class Logic
{
    void checkPerfect(int iNum)
    {
        int iCnt = 0, iSum = 0;

        for(iCnt = 1; iCnt <= iNum / 2; iCnt++)
        {
            if(iNum % iCnt == 0)
            {
                iSum = iSum + iCnt;
            }
        }

        if(iSum == iNum)
        {
            System.out.println("Perfect Number.");
        }
        else
        {
            System.out.println("Not a Perfect Number.");
        }
    }
}

class CP_018
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.checkPerfect(6);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Number = 6
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Perfect Number.
//
////////////////////////////////////////////////////////////////////
