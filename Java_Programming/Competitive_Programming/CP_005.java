////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_005
//
//  Description       : Program to display the multiplication table
//                      of a given number from 1 to 10.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(1) - Executes the loop 10 times.
//
//  Space Complexity  : O(1) - Uses a constant amount of extra space.
//
////////////////////////////////////////////////////////////////////

class Logic
{
    void printTable(int iNum)
    {
        int iCnt = 0;

        for(iCnt = 1; iCnt <= 10; iCnt++)
        {
            System.out.println(iNum * iCnt);
        }
    }
}

class CP_005
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.printTable(5);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Number = 5
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  5
//  10
//  15
//  20
//  25
//  30
//  35
//  40
//  45
//  50
//
////////////////////////////////////////////////////////////////////
