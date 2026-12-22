////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_044
//
//  Description       : Program to count the number of vowels and
//                      consonants in a string.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(n) - Traverses each character of the string
//                      once.
//
//  Space Complexity  : O(n) - Uses a character array to store the
//                      characters of the string.
//
////////////////////////////////////////////////////////////////////

class CP_044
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
//  str = "Java Programming"
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Vowel : 5
//  Contents : 10
//
////////////////////////////////////////////////////////////////////