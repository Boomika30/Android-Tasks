#include <stdio.h>
// It includes functions for memory allocation, process control, random number generation, searching, sorting, and converting data types
#include<stdlib.h>

// Calloc
int main(){
    int n ;
    printf("Enter the size of the array\n");
    scanf("%d", &n);

    int* p = (int*) calloc(n, sizeof(int));

    // If i remove the initialization of the the array. It initialized to zero.
    for (int i = 0; i < n; i++)
    {
        p[i] = i + 1;
    }
    
    p[1] = 6;
    free(p);
    for (int i = 0; i < n; i++)
    {
        printf("%d ", p[i]);
    }
}