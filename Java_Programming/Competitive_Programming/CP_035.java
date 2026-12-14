////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_035
//
//  Description       : Program to remove duplicate elements from
//                      an ArrayList while maintaining insertion
//                      order using LinkedHashSet.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 14/12/2026
//
//  Time Complexity   : O(n) - Where n is the number of elements
//
//  Space Complexity  : O(n) - For storing unique elements in a Set
//
////////////////////////////////////////////////////////////////////

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

class CP_035
{
    public static void main(String A[])
    {
        ArrayList<Integer> list = new ArrayList<Integer>(Arrays.asList(10, 20, 10, 30, 20, 40));

        Set<Integer> set = new LinkedHashSet<>(list);

        list.clear();
        list.addAll(set);

        for(int num : list)
        {
            System.out.println(num + " ");
        }
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  ArrayList = [10, 20, 10, 30, 20, 40]
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  10
//  20
//  30
//  40
//
////////////////////////////////////////////////////////////////////