//////////////////////////////////////////////////////////////////
//
//  File Name         : PP_354
//
//  Description       : Program to display file information such as
//                      file name, inode number, and file size using
//                      the stat() system call.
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
//  Function Name     : DisplayFileInformation
//
//  Description       : Retrieves file information using stat()
//                      and displays the file name, inode number,
//                      and file size.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 01/12/2026
//
//  Input             : FileName - Name of the file.
//
//  Output            : Displays file name, inode number, and
//                      file size.
//
//  Time Complexity   : O(1) - At program-level abstraction.
//
//  Space Complexity  : O(1)
//
//////////////////////////////////////////////////////////////////

void DisplayFileInformation(char FileName[])
{
    struct stat sobj;

    stat(FileName, &sobj);

    printf("File Name : %s\n", FileName);
    printf("Inode Number : %llu\n", sobj.st_ino);
    printf("File Size is : %d\n", sobj.st_size);
}

//////////////////////////////////////////////////////////////////
//
//  Function Name     : main
//
//  Description       : Accepts a file name from the user and calls
//                      DisplayFileInformation() to display its
//                      information.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 01/12/2026
//
//  Input             : File name
//
//  Output            : Displays file information.
//
//  Time Complexity   : O(1) - At program-level abstraction.
//
//  Space Complexity  : O(1)
//
//////////////////////////////////////////////////////////////////

int main()
{
    char Fname[30] = {'\0'};

    printf("Enter the file name : \n");
    scanf("%[^'\n']s", Fname);

    DisplayFileInformation(Fname);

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
//  File Name : program594.c
//  Inode Number : 123456
//  File Size is : 1250
//
//  Note : Inode number and file size are illustrative examples.
//         Actual values depend on the specified file.
//
//////////////////////////////////////////////////////////////////