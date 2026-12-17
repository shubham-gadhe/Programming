////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_009
//
//  Description       : Program to calculate the sum of even digits
//                      and odd digits separately in a given number.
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
    void SumEvenOddDigits(int n)
    {
        int iNo = 0, iDigit = 0, iEvenSum = 0, iOddSum = 0;

        iNo = n;

        while(iNo > 0)
        {
            iDigit = iNo % 10;

            if(iDigit % 2 == 0)
            {
                iEvenSum = iEvenSum + iDigit;
            }
            else
            {
                iOddSum = iOddSum + iDigit;
            }

            iNo = iNo / 10;
        }

        System.out.println("Sum of Even Digits : " + iEvenSum);
        System.out.println("Sum of Odd Digits : " + iOddSum);
    }
}

class CP_009
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.SumEvenOddDigits(123456);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Number = 123456
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Sum of Even Digits : 12
//  Sum of Odd Digits : 9
//
////////////////////////////////////////////////////////////////////
