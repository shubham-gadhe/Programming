////////////////////////////////////////////////////////////////////
//
//  File Name         : PP_004
//
//  Description       : JavaScript program to perform addition of two numbers using user input.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 28/12/2026
//
//  Time Complexity   : O(1)
//  Space Complexity  : O(1)
//
////////////////////////////////////////////////////////////////////

function Addition(no1, no2)
{
    let Ans = 0;

    Ans = no1 + no2;

    return Ans;
}

function Main()
{
    let iRet = 0
    
    let input1 = prompt("Enter the First Number : ");
    let input2 = prompt("Enter the Second Number : ");

    let num1 = Number(input1)
    let num2 = Number(input2)

    iRet = Addition(num1, num2);

    console.log(`The Sum of ${num1} and ${num2} is : ${iRet}`)
    alert(`The Sum is : ${iRet}`);
}

Main()

////////////////////////////////////////////////////////////////////
//
//  Sample Input:
//
//  Enter the First Number : 10
//  Enter the Second Number : 20
//
////////////////////////////////////////////////////////////////////
//
//  Sample Output:
//
//  The Sum of 10 and 20 is : 30
//  The Sum is : 30
//
////////////////////////////////////////////////////////////////////