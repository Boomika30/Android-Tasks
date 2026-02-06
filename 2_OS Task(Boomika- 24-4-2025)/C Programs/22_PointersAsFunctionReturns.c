#include <stdio.h>
#include <stdlib.h>

// 1st method
int Add(int a, int b){ // Called function
    int c = a + b;
    return c;
}

int main(){ // Calling function
    int a = 2, b = 5;
    int c = Add(a, b); // Call by value
    printf("%d", c);
}

// 2nd method
int Add(int *a, int * b){
    int c = *a + *b;
    return c;
}

int main(){
    int a = 2, b = 5;
    int c = Add(&a, &b); // Call by reference
    printf("%d", c);
}

// 3rd method - Pointers in function 
int *Add(int* a, int* b){
    int * c = (int*) malloc(sizeof(int));
    *c = *a + *b;
    return c;
}

int main(){
    int a = 2, b = 5;
    int * ptr = Add(&a, &b);
    printf("%d", *ptr);
}