////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_004
//
//  Description       : Program to find the minimum of three numbers.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(1) - Performs a maximum of three comparisons.
//
//  Space Complexity  : O(1) - Uses a constant amount of extra space.
//
////////////////////////////////////////////////////////////////////

class Logic
{
    void findMin(int a, int b, int c)
    {
        if((a < b) && (a < c))
        {
            System.out.print("Smallest Number is : " + a);
        }
        else if((b < a) && (b < c))
        {
            System.out.print("Smallest Number is : " + b);
        }
        else if((c < a) && (c < b))
        {
            System.out.print("Smallest Number is : " + c);
        }
    }
}

class CP_004
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.findMin(3, 7, 2);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Numbers = 3, 7, 2
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Smallest Number is : 2
//
////////////////////////////////////////////////////////////////////
