#include <stdio.h>
#include <string.h>

// Character Arrays - Creating a string(Group of characters)
void main(){
    char C[30];
    C[0] = 'B';
    C[1] = 'O';
    C[2] = 'O';
    C[3] = 'M';
    C[4] = 'I';
    C[5] = 'K';
    C[6] = 'A';
    C[7] = '\0';

    printf("%s\n", C);
    char name[] = {'b', 'o', 'o', 'm', 'i', 'k', 'a', '\0'};
    char father_name [] = "Gajendiran";
    printf("%d\n", sizeof(name));
    printf("%d\n", sizeof(father_name)); // it also add the space terminator so it is 11
    printf("%d\n", strlen(father_name)); // the length is 10, it counts the letters only
    printf("%d", strlen(C));
}