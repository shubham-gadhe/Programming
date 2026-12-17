////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_006
//
//  Description       : Program to check whether a given number
//                      is a Prime Number or not.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(n) - Checks divisibility up to N / 2.
//
//  Space Complexity  : O(1) - Uses a constant amount of extra space.
//
////////////////////////////////////////////////////////////////////

class Logic
{
    void checkPrime(int iNum)
    {
        int iCnt = 0;

        for(iCnt = 2; iCnt <= iNum / 2; iCnt++)
        {
            if(iNum % iCnt == 0)
            {
                System.out.print("Number is Not Prime.");
                return;
            }
        }

        System.out.print("Number is Prime Number.");
    }
}

class CP_006
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.checkPrime(11);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Number = 11
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Number is Prime Number.
//
////////////////////////////////////////////////////////////////////
