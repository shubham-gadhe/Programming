////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_019
//
//  Description       : Program to find the largest digit present
//                      in a given number.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(n) - Iterates through each digit of the number.
//
//  Space Complexity  : O(1) - Uses a constant amount of extra space.
//
////////////////////////////////////////////////////////////////////

class Logic
{
    void findLargestDigit(int iNum)
    {
        int iDigit = 0, iComp = 0;
        int iNo = iNum;

        while(iNo > 0)
        {
            iDigit = iNo % 10;

            if(iComp < iDigit)
            {
                iComp = iDigit;
            }

            iNo = iNo / 10;
        }

        System.out.println("Largest Digit is : " + iComp);
    }
}

class CP_019
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.findLargestDigit(83429);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Number = 83429
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Largest Digit is : 9
//
////////////////////////////////////////////////////////////////////
