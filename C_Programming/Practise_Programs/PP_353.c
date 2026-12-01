//////////////////////////////////////////////////////////////////
//
//  File Name         : PP_353
//
//  Description       : Program to calculate the size of a file
//                      using the stat() system call.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 01/12/2026
//
//  Time Complexity   : O(1) - At program-level abstraction
//
//  Space Complexity  : O(1)
//
//////////////////////////////////////////////////////////////////

#include<stdio.h>
#include<fcntl.h>
#include<unistd.h>
#include<string.h>
#include<sys/stat.h>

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
//  Function Name     : CalculateFileSize
//
//  Description       : Retrieves file information using stat()
//                      and returns the file size in bytes.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 01/12/2026
//
//  Input             : FileName - Name of the file.
//
//  Output            : Returns the file size in bytes.
//
//  Time Complexity   : O(1) - At program-level abstraction.
//
//  Space Complexity  : O(1)
//
//////////////////////////////////////////////////////////////////

int CalculateFileSize(char FileName[])
{
    struct stat sobj;

    stat(FileName, &sobj);

    return sobj.st_size;
}

//////////////////////////////////////////////////////////////////
//
//  Function Name     : main
//
//  Description       : Accepts a file name from the user, calls
//                      CalculateFileSize(), and displays the
//                      returned file size.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 01/12/2026
//
//  Input             : File name
//
//  Output            : Displays the file size in bytes.
//
//  Time Complexity   : O(1) - At program-level abstraction.
//
//  Space Complexity  : O(1)
//
//////////////////////////////////////////////////////////////////

int main()
{
    char Fname[30] = {'\0'};
    int iRet = 0;

    printf("Enter the file name : \n");
    scanf("%[^'\n']s", Fname);

    iRet = CalculateFileSize(Fname);

    printf("File Size is : %d bytes\n", iRet);

    return 0;
}

//////////////////////////////////////////////////////////////////
//
//  Sample Input
//
//  Enter the file name :
//  program594.c
//
//////////////////////////////////////////////////////////////////
//
//  Sample Output
//
//  File Size is : 1250 bytes
//
//  Note : The file size shown is an illustrative example.
//         Actual output depends on the file contents.
//
//////////////////////////////////////////////////////////////////