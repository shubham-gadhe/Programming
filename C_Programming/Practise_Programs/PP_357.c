
//////////////////////////////////////////////////////////////////
//
//  File Name         : PP_357
//
//  Description       : Program to count the total number of capital
//                      letters in a file using read() system call.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 04/12/2026
//
//  Time Complexity   : O(n)
//
//  Space Complexity  : O(1) - Fixed-size buffer
//
//////////////////////////////////////////////////////////////////

#include<stdio.h>
#include<fcntl.h>
#include<unistd.h>
#include<string.h>

//////////////////////////////////////////////////////////////////
//
//  Macro Name        : BUFFER_SIZE
//
//  Description       : Defines the size of the character buffer.
//
//  Value             : 1024
//
//////////////////////////////////////////////////////////////////

#define BUFFER_SIZE 1024

//////////////////////////////////////////////////////////////////
//
//  Function Name     : CountCapital
//
//  Description       : Opens the specified file in read-only mode,
//                      reads its contents in chunks, and counts
//                      the uppercase English alphabet characters
//                      from 'A' to 'Z'.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 04/12/2026
//
//  Input             : FileName - Name of the file.
//
//  Output            : Returns the total number of capital letters.
//                      Returns -1 if the file cannot be opened.
//
//  Time Complexity   : O(n), where n is the file size in bytes.
//
//  Space Complexity  : O(1), due to the fixed-size buffer.
//
//////////////////////////////////////////////////////////////////

int CountCapital(char *FileName)
{
    char Buffer[BUFFER_SIZE] = {'\0'};
    int iRet = 0, iCount = 0, i = 0, fd = 0;

    fd = open(FileName, O_RDONLY);

    if(fd == -1)
    {
        printf("Unable to open file\n");
        return -1;
    }

    while((iRet = read(fd, Buffer, sizeof(Buffer))) != 0)
    {
        for(i = 0; i < iRet; i++)
        {
            if(Buffer[i] >= 'A' && Buffer[i] <= 'Z')
            {
                iCount++;
            }
        }

        memset(Buffer, '\0', sizeof(Buffer));
    }

    return iCount;
}

//////////////////////////////////////////////////////////////////
//
//  Function Name     : main
//
//  Description       : Accepts a file name from the user, calls
//                      CountCapital(), and displays the number
//                      of uppercase letters in the file.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 04/12/2026
//
//  Input             : File name
//
//  Output            : Displays the total number of capital letters.
//
//  Time Complexity   : O(n), where n is the file size in bytes.
//
//  Space Complexity  : O(1), due to the fixed-size buffer.
//
//////////////////////////////////////////////////////////////////

int main()
{
    char Fname[30] = {'\0'};
    int iRet = 0;

    printf("Enter the file name : \n");
    scanf("%[^'\n']s", Fname);

    iRet = CountCapital(Fname);

    printf("Numbers of Capital Characters are  : %d\n", iRet);

    return 0;
}

//////////////////////////////////////////////////////////////////
//
//  Sample Input
//
//  Enter the file name :
//  Demo.txt
//
//  File Content :
//  Jay Ganesh Marvellous Infosystems
//
//////////////////////////////////////////////////////////////////
//
//  Sample Output
//
//  Numbers of Capital Characters are  : 3
//
//////////////////////////////////////////////////////////////////
