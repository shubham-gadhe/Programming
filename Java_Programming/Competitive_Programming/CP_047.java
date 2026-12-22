////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_047
//
//  Description       : Program to find the second highest element
//                      in an ArrayList using Collections.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(n log n) - Uses Collections.sort() to sort
//                      the ArrayList.
//
//  Space Complexity  : O(n) - Uses an ArrayList to store the
//                      elements.
//
////////////////////////////////////////////////////////////////////

import java.util.ArrayList;
import java.util.Collections;

class CP_047
{
    public static void main(String A[])
    {
        ArrayList<Integer> Arr = new ArrayList<Integer>();

        Arr.add(10);
        Arr.add(50);
        Arr.add(30);
        Arr.add(40);
        Arr.add(20);

        Collections.sort(Arr);

        int iSecondHighest = Arr.get(Arr.size() - 2);

        System.out.println("Second Higest element is : " + iSecondHighest);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Arr = [10, 50, 30, 40, 20]
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Second Higest element is : 40
//
////////////////////////////////////////////////////////////////////