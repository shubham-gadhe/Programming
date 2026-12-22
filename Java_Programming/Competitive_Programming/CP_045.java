////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_045
//
//  Description       : Program to count the number of words in
//                      a string.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(n) - Traverses each character of the
//                      string once.
//
//  Space Complexity  : O(n) - Uses a character array to store
//                      the characters of the string.
//
////////////////////////////////////////////////////////////////////

class CP_045
{
    public static void main(String A[])
    {
        String str = "Java is a programming language";

        char chars[] = str.toCharArray();

        int i = 0, iCount = 0;

        for(i = 0; i < chars.length; i++)
        {
            if(chars[i] != ' ' && (i == 0 || chars[i - 1] == ' '))
            {
                iCount++;
            }
        }

        System.out.println("Total words : " + iCount);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  str = "Java is a programming language"
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Total words : 5
//
////////////////////////////////////////////////////////////////////