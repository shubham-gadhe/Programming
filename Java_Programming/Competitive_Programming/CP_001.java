////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_001
//
//  Description       : Program to calculate the sum of all digits
//                      present in a given number.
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
    void SumOfDigits(int iNum)
    {
        int iCnt = 0, iSum = 0, iNo = 0, iDigit = 0;

        iNo = iNum;

        while(iNo > 0)
        {
            iDigit = iNo % 10;

            iSum = iSum + iDigit;

            iNo = iNo / 10;
        }

        System.out.print("Sum of Digits Are : " + iSum);
    }
}

class CP_001
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.SumOfDigits(1234);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Number = 1234
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Sum of Digits Are : 10
//
////////////////////////////////////////////////////////////////////
