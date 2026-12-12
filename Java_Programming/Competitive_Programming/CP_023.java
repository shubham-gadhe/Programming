////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_023
//
//  Description       : Program to reverse the given string
//                      using the inbuilt reverse() method
//                      of the StringBuilder class.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 12/12/2026
//
//  Time Complexity   : O(n) - Where n is the length of the string
//
//  Space Complexity  : O(n) - For storing the reversed string
//
////////////////////////////////////////////////////////////////////

import java.util.Scanner;

class CP_023
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the String : ");
        String str = sobj.nextLine();

        String reversed = new StringBuilder(str).reverse().toString();

        System.out.println("Reversed String : " + reversed);

        sobj.close();
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Enter the String : India
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Reversed String : aidnI
//
////////////////////////////////////////////////////////////////////