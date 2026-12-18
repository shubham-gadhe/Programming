////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_011
//
//  Description       : Program to check whether a given year
//                      is a Leap Year or not.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(1) - Performs a constant number of operations.
//
//  Space Complexity  : O(1) - Uses a constant amount of extra space.
//
////////////////////////////////////////////////////////////////////

class Logic
{
    void checkLeapYear(int year)
    {
        if((year % 400 == 0) || ((year % 4 == 0) && (year % 100 != 0)))
        {
            System.out.println("Leap Year.");
        }
        else
        {
            System.out.println("Not a Leap year.");
        }
    }
}

class CP_011
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.checkLeapYear(2024);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Year = 2024
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Leap Year.
//
////////////////////////////////////////////////////////////////////
