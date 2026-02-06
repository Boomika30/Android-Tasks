#include <stdio.h>

void main(){
    char name[8] = "Boomika";
    char *arr ;
    printf("%s\n", name);
    arr = name;
    arr[1] = 'h';
    printf("%c\n", arr[3]);
    printf("%c\n", name[2]);
    printf("%s\n", arr);
}