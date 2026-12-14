////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_037
//
//  Description       : Program to find the largest of three numbers
//                      without using Math.max().
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 14/12/2026
//
//  Time Complexity   : O(n) - Iterates through the array once.
//
//  Space Complexity  : O(1) - Uses a constant amount of extra space.
//
////////////////////////////////////////////////////////////////////

class CP_037
{
    public static void main(String A[])
    {
        int Arr [] = {10, 25, 15};

        int iMax = 0;
        int i = 0;

        for(i = Arr.length - 1; i > 0; i--)
        {
            if(Arr[i] > iMax)
            {
                iMax = Arr[i];
            }
        }

        System.out.println("Largest number is : " + iMax);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Arr = {10, 25, 15}
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Largest number is : 25
//
////////////////////////////////////////////////////////////////////