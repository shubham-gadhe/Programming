////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_030
//
//  Description       : Program to find the largest element
//                      in the given array using a for loop.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 13/12/2026
//
//  Time Complexity   : O(n) - Where n is the number of elements
//
//  Space Complexity  : O(1) - Uses constant extra space
//
////////////////////////////////////////////////////////////////////

class CP_030
{
    public static void main(String A[])
    {
        int i = 0, iMax = 0;

        int Arr[] = {10, 50, 30, 40, 20};

        for(i = 0; i < Arr.length - 1; i++)
        {
            if(Arr[i] > iMax)
            {
                iMax = Arr[i];
            }
        }

        System.out.println("Largest Element is : " + iMax);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Arr[] = {10, 50, 30, 40, 20}
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Largest Element is : 50
//
////////////////////////////////////////////////////////////////////