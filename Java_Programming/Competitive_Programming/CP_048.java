////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_048
//
//  Description       : Program to swap two numbers without using
//                      a third variable.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(1) - Performs a fixed number of assignment
//                      operations.
//
//  Space Complexity  : O(1) - Uses a fixed number of variables.
//
////////////////////////////////////////////////////////////////////

class CP_048
{
    public static void main(String A[])
    {
        int x = 10, y = 20, temp = 0;

        temp = x;
        x = y;
        y = temp;

        System.out.println("x = " + x + "\ny = " + y );
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  x = 10
//  y = 20
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  x = 20
//  y = 10
//
////////////////////////////////////////////////////////////////////