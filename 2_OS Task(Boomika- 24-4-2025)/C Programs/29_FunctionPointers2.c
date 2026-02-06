#include <stdio.h>

// Function pointers
void printHello(char * c){
    printf("Hello %s", c);
}

void main(){
    void (*ptr) (char*);
    ptr = printHello;
    ptr("Boomika");
}