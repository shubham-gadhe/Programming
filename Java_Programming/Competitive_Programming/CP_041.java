////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_041
//
//  Description       : Program to find the smallest element
//                      in an array.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 15/12/2026
//
//  Time Complexity   : O(n) - Iterates through the array once.
//
//  Space Complexity  : O(1) - Uses a constant amount of extra space.
//
////////////////////////////////////////////////////////////////////

class CP_041
{
    public static void main(String A[])
    {
        int Arr[] = {30, 10, 50, 20, 40};

        int i = 0, iSmall = Arr[0];

        for(i = Arr.length - 1; i >= 0; i--)
        {
            if(Arr[i] < iSmall)
            {
                iSmall = Arr[i];
            }
        }

        System.out.println("Smallest Number is : " + iSmall);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Arr = {30, 10, 50, 20, 40}
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Smallest Number is : 10
//
////////////////////////////////////////////////////////////////////