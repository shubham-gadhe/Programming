////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_003
//
//  Description       : Program to find the maximum of two numbers.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(1) - Performs a single comparison.
//
//  Space Complexity  : O(1) - Uses a constant amount of extra space.
//
////////////////////////////////////////////////////////////////////

class Logic
{
    void findMax(int a, int b)
    {
        if(a < b)
        {
            System.out.print("Greater Number is : " + b);
        }
        else
        {
            System.out.print("Greater Number is : " + a);
        }
    }
}

class CP_003
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.findMax(20, 15);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Numbers = 20, 15
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Greater Number is : 20
//
////////////////////////////////////////////////////////////////////
