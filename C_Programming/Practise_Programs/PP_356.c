//////////////////////////////////////////////////////////////////
//
//  File Name         : PP_356
//
//  Description       : Program to copy the contents of a source
//                      file into a destination file using
//                      open(), creat(), read(), and write().
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 02/12/2026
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
//  Function Name     : FileCopy
//
//  Description       : Opens the source file in read-only mode,
//                      creates the destination file, and copies
//                      the source contents into the destination
//                      file in chunks of 1024 bytes.
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 02/12/2026
//
//  Input             : FileNameSrc  - Source file name.
//                      FileNameDest - Destination file name.
//
//  Output            : Copies the source file contents into the
//                      destination file.
//
//  Time Complexity   : O(n), where n is the source file size.
//
//  Space Complexity  : O(1), due to the fixed-size buffer.
//
//////////////////////////////////////////////////////////////////

void FileCopy(char FileNameSrc[], char FileNameDest[])
{
    char Buffer[BUFFER_SIZE] = {'\0'};
    int iRet = 0, fdSrc = 0, fdDest = 0;

    fdSrc = open(FileNameSrc, O_RDONLY);

    if(fdSrc == -1)
    {
        printf("Unable to open Source file\n");
        return;
    }

    fdDest = creat(FileNameDest, 0777);

    if(fdSrc == -1)
    {
        printf("Unable to Create Destination file\n");
        return;
    }

    while((iRet = read(fdSrc, Buffer, sizeof(Buffer))) != 0)
    {
        write(fdDest, Buffer, iRet);
        memset(Buffer, '\0', sizeof(Buffer));
    }

    close(fdSrc);
    close(fdDest);
}

//////////////////////////////////////////////////////////////////
//
//  Function Name     : main
//
//  Description       : Accepts source and destination file names
//                      from the user and calls FileCopy().
//
//  Author            : Shubham Somanath Gadhe
//  Date              : 02/12/2026
//
//  Input             : Source file name and destination file name.
//
//  Output            : Copies the source file into the destination
//                      file.
//
//  Time Complexity   : O(n), where n is the source file size.
//
//  Space Complexity  : O(1), due to the fixed-size buffer.
//
//////////////////////////////////////////////////////////////////

int main()
{
    char FnameSrc[30] = {'\0'};
    char FnameDest[30] = {'\0'};

    printf("Enter the Source File name : \n");
    scanf("%[^'\n']s", FnameSrc);

    printf("Enter the Destination File name : \n");
    scanf(" %[^'\n']s", FnameDest);

    FileCopy(FnameSrc, FnameDest);

    return 0;
}

//////////////////////////////////////////////////////////////////
//
//  Sample Input
//
//  Enter the Source File name :
//  program594.c
//  Enter the Destination File name :
//  Copy.c
//
//////////////////////////////////////////////////////////////////
//
//  Sample Output
//
//  Copies the contents of program594.c into Copy.c.
//
//  Note : The destination file is created with the requested
//         permissions 0777, subject to the system's umask.
//
//////////////////////////////////////////////////////////////////