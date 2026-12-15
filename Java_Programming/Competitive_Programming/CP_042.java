////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_042
//
//  Description       : Program to count the frequency of each
//                      element in an array.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 15/12/2026
//
//  Time Complexity   : O(n²) - Uses nested loops to compare elements.
//
//  Space Complexity  : O(n) - Uses a boolean array to track
//                      visited elements.
//
////////////////////////////////////////////////////////////////////

class CP_042
{
    public static void main(String A[])
    {
        int Arr[] = {10, 20, 10, 30, 20, 10};

        int i = 0, j = 0, iCount = 0;

        boolean iCnt[] = new boolean[Arr.length];

        for(i = 0; i < Arr.length; i++)
        {
            if(iCnt[i] == true)
            {
                continue;
            }

            iCount = 1;

            for(j = i + 1; j < Arr.length; j++)
            {
                if(Arr[i] == Arr[j])
                {
                    iCount++;
                    iCnt[j] = true;
                }
            }

            System.out.println(Arr[i] + " -> " + iCount);
        }
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Arr = {10, 20, 10, 30, 20, 10}
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  10 -> 3
//  20 -> 2
//  30 -> 1
//
////////////////////////////////////////////////////////////////////