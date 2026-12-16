////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_002
//
//  Description       : Program to check whether a given number
//                      is a Palindrome or not.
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
    void checkPalindrome(int iNum)
    {
        int iNo = 0, iDigit = 0;
        int iRev = 0;

        iNo = iNum;

        while(iNo > 0)
        {
            iDigit = iNo % 10;

            iRev = (iRev * 10) + iDigit;

            iNo = iNo / 10;
        }

        if(iRev == iNum)
        {
            System.out.print("Given number is Palindrome.");
        }
        else
        {
            System.out.print("Given number is not palindrome.");
        }
    }
}

class CP_002
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.checkPalindrome(121);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Number = 121
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Given number is Palindrome.
//
////////////////////////////////////////////////////////////////////
