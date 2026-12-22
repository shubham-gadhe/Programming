////////////////////////////////////////////////////////////////////
//
//  File Name         : CP_049
//
//  Description       : Program to create a calculator that performs
//                      addition, subtraction, multiplication, and
//                      division using a switch statement.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 26/06/2026
//
//  Time Complexity   : O(1) - Performs a fixed number of operations
//                      using a switch statement.
//
//  Space Complexity  : O(1) - Uses a fixed number of variables.
//
////////////////////////////////////////////////////////////////////

import java.util.Scanner;

class CP_049
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        double dNo1 = 0, dNo2 = 0, dResult = 0;
        char cOperator = '\0';

        System.out.println("Enter First Number : ");
        dNo1 = sobj.nextInt();

        System.out.println("Enter Second Number : ");
        dNo2 = sobj.nextInt();

        System.out.println("Enter Operator (+,-,*,/) : ");
        cOperator = sobj.next().charAt(0);

        switch(cOperator)
        {
            case '+':
            dResult = dNo1 + dNo2;
            break;

            case '-':
            dResult = dNo1 - dNo2;
            break;

            case '*':
            dResult = dNo1 * dNo2;
            break;

            case '/':
                if(dNo2 != 0)
                {
                    dResult = dNo1 / dNo2;
                }
                else
                {
                    System.out.println("Division By Zero not Allowed");
                    sobj.close();
                    return;
                }
                break;

            default:
                System.out.println("Invalid Operator!");
                sobj.close();
                return;
        }

        System.out.println("Result : " + dResult);
    }
}

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Enter First Number :
//  20
//  Enter Second Number :
//  10
//  Enter Operator (+,-,*,/) :
//  +
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  Result : 30.0
//
////////////////////////////////////////////////////////////////////