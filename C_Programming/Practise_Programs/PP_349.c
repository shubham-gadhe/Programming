//////////////////////////////////////////////////////////////////
//
//  File Name         : PP_349
//
//  Description       : Program to accept a file name from the user,
//                      open the file in read-only mode, and display
//                      its contents using read() and write().
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 29/11/2026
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
//  Function Name     : main
//
//  Description       : Accepts a file name from the user, opens
//                      the specified file in read-only mode,
//                      reads its contents in chunks of 1024 bytes,
//                      and displays them on standard output.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 29/11/2026
//
//  Input             : File name
//
//  Output            : Displays the contents of the specified file.
//
//  Time Complexity   : O(n), where n is the file size in bytes.
//
//  Space Complexity  : O(1), due to the fixed-size buffer.
//
//////////////////////////////////////////////////////////////////

int main()
{
    char Buffer[BUFFER_SIZE] = {'\0'};
    char Fname[30] = {'\0'};
    int iRet = 0, fd = 0;

    printf("Enter the file name : \n");
    scanf("%[^'\n']s", Fname);

    fd = open(Fname, O_RDONLY);

    if(fd == -1)
    {
        printf("Unable to open file\n");
        return -1;
    }

    while((iRet = read(fd, Buffer, sizeof(Buffer))) != 0)
    {
        write(1, Buffer, iRet);
        memset(Buffer, '\0', sizeof(Buffer));
    }

    close(fd);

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
//  Displays the contents of program594.c on the screen.
//  (Output depends on the contents of the specified file.)
//
//////////////////////////////////////////////////////////////////