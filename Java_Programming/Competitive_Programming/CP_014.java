////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_014
//
//  Description       : Program to display each digit of a given
//                      number using recursion.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(n) - Processes each digit once.
//
//  Space Complexity  : O(n) - Uses recursive function call stack
//                      for each digit.
//
////////////////////////////////////////////////////////////////////

class Logic
{
    void printDigits(int iNum)
    {
        if(iNum == 0)
        {
            return;
        }

        printDigits(iNum / 10);

        System.out.println(iNum % 10);
    }
}

class CP_014
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.printDigits(9876);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Number = 9876
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  9
//  8
//  7
//  6
//
////////////////////////////////////////////////////////////////////
