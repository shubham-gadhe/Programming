////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_050
//
//  Description       : Program to find the sum of all digits of
//                      a given number.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(log n) - Processes each digit of the
//                      number once.
//
//  Space Complexity  : O(1) - Uses a fixed number of variables.
//
////////////////////////////////////////////////////////////////////

class CP_050
{
    public static void main(String A[])
    {
        int iNo = 12345;
        int iDigit = 0, iSum = 0;

        while(iNo != 0)
        {
            iDigit = iNo % 10;
            iSum = iSum + iDigit;
            iNo = iNo / 10;
        }

        System.out.println("Sum of the Number is : " + iSum);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  iNo = 12345
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Sum of the Number is : 15
//
////////////////////////////////////////////////////////////////////