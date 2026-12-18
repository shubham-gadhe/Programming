////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_015
//
//  Description       : Program to calculate the power of a number
//                      using a loop.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(n) - Executes the loop according to
//                      the exponent value.
//
//  Space Complexity  : O(1) - Uses a constant amount of extra space.
//
////////////////////////////////////////////////////////////////////

class Logic
{
    void calculatePower(int iBase, int iExp)
    {
        int iCnt = 0;
        int iResult = 1;

        for(iCnt = 1; iCnt <= iExp; iCnt++)
        {
            iResult = iResult * iBase;
        }

        System.out.println(iResult);
    }
}

class CP_015
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.calculatePower(2, 5);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Base = 2
//  Exponent = 5
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  32
//
////////////////////////////////////////////////////////////////////
