////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_020
//
//  Description       : Program to find the smallest digit present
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
    void findSmallestDigit(int iNum)
    {
        int iDigit = 0, iComp = 0;
        int iNo = iNum;

        while(iNo > 0)
        {
            iDigit = iNo % 10;

            if(iComp == 0)
            {
                iComp = iDigit;
            }

            if(iComp > iDigit)
            {
                iComp = iDigit;
            }

            iNo = iNo / 10;
        }

        System.out.println("Smallest Digit is : " + iComp);
    }
}

class CP_020
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.findSmallestDigit(45872);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Number = 45872
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Smallest Digit is : 2
//
////////////////////////////////////////////////////////////////////
