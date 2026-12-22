////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_046
//
//  Description       : Program to create a Student class with a
//                      parameterized constructor to initialize
//                      student details and display them.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(1) - Initializes and displays student
//                      details using a fixed number of operations.
//
//  Space Complexity  : O(1) - Uses a fixed number of variables
//                      to store student details.
//
////////////////////////////////////////////////////////////////////

class Student
{
    String name;
    int rollNo;
    double marks;

    public Student(String name, int rollNo, double marks)
    {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public void display()
    {
        System.out.println("Name : " + name);
        System.out.println("Roll No : " + rollNo);
        System.out.println("Marks : " + marks);
    }   
}

class CP_046
{
    public static void main(String A[])
    {
        Student sobj = new Student("Shubham", 11, 78.88);

        sobj.display();
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Student sobj = new Student("Shubham", 11, 78.88);
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Name : Shubham
//  Roll No : 11
//  Marks : 78.88
//
////////////////////////////////////////////////////////////////////