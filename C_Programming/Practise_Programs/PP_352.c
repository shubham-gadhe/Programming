//////////////////////////////////////////////////////////////////
//
//  File Name         : PP_352
//
//  Description       : Program to calculate the size of a file
//                      by reading its contents in chunks using
//                      the read() system call.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 30/11/2026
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
//  Function Name     : CalculateFileSize
//
//  Description       : Opens the specified file in read-only mode,
//                      reads its contents in chunks, and calculates
//                      the total file size in bytes.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 30/11/2026
//
//  Input             : FileName - Name of the file.
//
//  Output            : Returns the total file size in bytes.
//                      Returns 0 if the file cannot be opened.
//
//  Time Complexity   : O(n), where n is the file size in bytes.
//
//  Space Complexity  : O(1), due to the fixed-size buffer.
//
//////////////////////////////////////////////////////////////////

int CalculateFileSize(char FileName[])
{
    char Buffer[BUFFER_SIZE] = {'\0'};
    int iRet = 0, fd = 0, iSize = 0;

    fd = open(FileName, O_RDONLY);

    if(fd == -1)
    {
        printf("Unable to open file\n");
        return iSize;
    }

    while((iRet = read(fd, Buffer, sizeof(Buffer))) != 0)
    {
        iSize = iSize + iRet;
    }

    close(fd);

    return iSize;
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
//  Date              : 30/11/2026
//
//  Input             : File name
//
//  Output            : Displays the file size in bytes.
//
//  Time Complexity   : O(n), where n is the file size in bytes.
//
//  Space Complexity  : O(1), due to the fixed-size buffers.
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