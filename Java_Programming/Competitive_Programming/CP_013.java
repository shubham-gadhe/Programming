////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_013
//
//  Description       : Program to check whether a given number
//                      is divisible by both 5 and 11.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(1) - Performs two modulus operations
//                      and one logical comparison.
//
//  Space Complexity  : O(1) - Uses a constant amount of extra space.
//
////////////////////////////////////////////////////////////////////

class Logic
{
    void checkDivisible(int iNum)
    {
        if(iNum % 5 == 0 && iNum % 11 == 0)
        {
            System.out.println("Number is Divisible.");
        }
        else
        {
            System.out.println("Number is not Divisible.");
        }
    }
}

class CP_013
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.checkDivisible(55);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Number = 55
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Number is Divisible.
//
////////////////////////////////////////////////////////////////////
