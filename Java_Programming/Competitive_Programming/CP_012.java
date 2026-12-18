////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_012
//
//  Description       : Program to display the grade based on
//                      the marks obtained by the student.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(1) - Performs a constant number of comparisons.
//
//  Space Complexity  : O(1) - Uses a constant amount of extra space.
//
////////////////////////////////////////////////////////////////////

class Logic
{
    void displayGrade(int iMarks)
    {
        if(iMarks >= 91 && iMarks <= 100)
        {
            System.out.println("A");
        }
        else if(iMarks >= 71 && iMarks <= 90)
        {
            System.out.println("B");
        }
        else if(iMarks >= 51 && iMarks <= 60)
        {
            System.out.println("C");
        }
        else
        {
            System.out.println("D");
        }
    }
}

class CP_012
{
    public static void main(String A[])
    {
        Logic lobj = new Logic();

        lobj.displayGrade(82);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Marks = 82
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  B
//
////////////////////////////////////////////////////////////////////
