//////////////////////////////////////////////////////////////////
//
//  File Name         : CP_031
//
//  Description       : Program to find the second largest element
//                      in the given array using a for loop.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 14/12/2026
//
//  Time Complexity   : O(n) - Where n is the number of elements
//
//  Space Complexity  : O(1) - Uses constant extra space
//
//////////////////////////////////////////////////////////////////

class CP_031
{
    public static void main(String A[])
    {
        int Arr[] = {10, 50, 30, 40, 20};

        int i = 0, iMax1 = Integer.MIN_VALUE, iMax2 = Integer.MIN_VALUE;

        for(i = 0; i < Arr.length; i++)
        {
            if(Arr[i] > iMax1)
            {
                iMax2 = iMax1;

                iMax1 = Arr[i];
            }
            else if(Arr[i] > iMax2 && Arr[i] != iMax1)
            {
                iMax2 = Arr[i];
            }
        }

        if(iMax2 == Integer.MIN_VALUE)
        {
            System.out.println("Second Largest element does not exist");
        }
        else
        {
            System.out.println("Second Largest element is : " + iMax2);
        }
    }
}

//////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Arr[] = {10, 50, 30, 40, 20}
//
//////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Second Largest element is : 40
//
//////////////////////////////////////////////////////////////////