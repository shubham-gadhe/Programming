////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_010
//
//  Description       : Program to check whether a given number
//                      is positive, negative, or zero.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(1) - Performs a maximum of two comparisons.
//
//  Space Complexity  : O(1) - Uses a constant amount of extra space.
//
////////////////////////////////////////////////////////////////////

class Logic
{
    void checkSign(int iNum)
    {
        if(iNum > 0)
        {
            System.out.println("Number is Positive Number.");
        }
        else if(iNum < 0)
        {
            System.out.println("Number is Negative Number.");
        }
        else
        {
            System.out.println("Number is Zero.");
        }
    }
}

class CP_010
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.checkSign(-8);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Number = -8
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Number is Negative Number.
//
////////////////////////////////////////////////////////////////////
