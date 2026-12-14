////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_036
//
//  Description       : Program to count the number of vowels
//                      and consonants in a given string using
//                      a for loop.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 14/12/2026
//
//  Time Complexity   : O(n) - Where n is the length of the string
//
//  Space Complexity  : O(n) - For storing characters in a character array
//
////////////////////////////////////////////////////////////////////

class CP_036
{
    public static void main(String A[])
    {
        String str = "Java Programming";

        int iCnt = 0, iVowel = 0, iContents = 0;

        char [] chars = str.toCharArray();

        for(iCnt = 0; iCnt < chars.length; iCnt++)
        {
            char ch = Character.toLowerCase(chars[iCnt]);

            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
            {
                iVowel++;
            }
            else if(ch >= 'a' && ch <= 'z')
            {
                iContents++;
            }
        }

        System.out.println("Vowel : " + iVowel);
        System.out.println("Contents : " + iContents);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  String str = "Java Programming";
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Vowel : 5
//  Contents : 9
//
////////////////////////////////////////////////////////////////////