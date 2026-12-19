////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_017
//
//  Description       : Program to display the digits of a given
//                      number in reverse order.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(n) - Processes each digit of the number once.
//
//  Space Complexity  : O(1) - Uses a constant amount of extra space.
//
////////////////////////////////////////////////////////////////////

class Logic
{
    void printReverse(int iNum)
    {
        int iRev = 0;

        while(iNum > 0)
        {
            iRev = iNum % 10;
            System.out.println(iRev);
            iNum = iNum / 10;
        }
    }
}

class CP_017
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.printReverse(10);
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
//  0
//  1
//
////////////////////////////////////////////////////////////////////
