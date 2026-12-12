////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_024
//
//  Description       : Program to reverse the given string
//                      using a for loop and StringBuilder class.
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

class CP_024
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the String : ");
        String str = sobj.nextLine();

        StringBuilder reversed = new StringBuilder();

        for(int i = str.length() - 1; i >= 0; i--)
        {
            reversed.append(str.charAt(i));
        }

        System.out.println("Reversed : " + reversed.toString());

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
//  Reversed : aidnI
//
////////////////////////////////////////////////////////////////////