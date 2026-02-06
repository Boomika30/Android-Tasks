#include <stdio.h>
// It includes functions for memory allocation, process control, random number generation, searching, sorting, and converting data types
#include <stdlib.h>

// Malloc
int main(){
    int n;
    printf("Enter the size of the array\n");
    scanf("%d", &n);

    int* p = (int*)malloc(n* sizeof(int));

    // If i take the initialization of an array it gives a garbage values
    for (int i = 0; i < n; i++)
    {
        p[i] = i+1;
    }
    free(p); // it free up the memory (deallocates memory)
    for (int i = 0; i < n; i++)
    {
        printf("%d ", p[i]);
    }
}