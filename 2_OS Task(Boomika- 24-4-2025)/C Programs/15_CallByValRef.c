#include <stdio.h>

// Call by value 

void increment(int a){ // copy of the variable not the original
    a = a + 1; // here only the value change to 11 but while calling the method it does not affect the original varible
}

void main(){
    int a = 10;
    increment(a); // it does not affect the original varible
    printf("%d", a);  // value 10
}

// Call by reference
void increment(int *a){ // address of the variable
    *a = *a + 1; // dereferencing, the value is 11, it affects the original variable
}

void main(){
    int a = 10;
    increment(&a); // affects the original, here we passing the memory location of the variable
    printf("%d", a); // value 11
}