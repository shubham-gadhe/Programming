////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_034
//
//  Description       : Program to create an Employee class with
//                      employee ID, name and salary. Displays
//                      employee details using objects.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 14/12/2026
//
//  Time Complexity   : O(1) - Displays a fixed number of employee
//                             details
//
//  Space Complexity  : O(1) - Creates a fixed number of objects
//
////////////////////////////////////////////////////////////////////

class Employee
{
    int id;
    String name;
    int salary;

    public Employee(int id, String name, int salary)
    {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public void Display()
    {
        System.out.println("Employee Id : " + id);
        System.out.println("Name : " + name);
        System.out.println("Salary : " + salary);
    }

}

class CP_034
{
    public static void main(String A[])
    {
        Employee eobj1 = new Employee(1, "Shubham", 1000000);
        Employee eobj2 = new Employee(2, "Jay", 5000);

        eobj1.Display();
        eobj2.Display();
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  (1, "Shubham", 1000000);
//  (2, "Jay", 5000);
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Employee Id : 1
//  Name : Shubham
//  Salary : 1000000
//
//  Employee Id : 2
//  Name : Jay
//  Salary : 5000
//
////////////////////////////////////////////////////////////////////