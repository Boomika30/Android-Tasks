#include <stdio.h>
#include <stdlib.h>

// Realloc is used to substitute the free(NULL, 0) and malloc (NULL, n*(sizeof(int))
// It also used to extend or reduce the array, with the new array or block. The elements are copied from the previous block.
void main(){
    int n ;
    printf("Enter the size of an array\n");
    scanf("%d", &n);

    int * A = (int *)malloc(n* sizeof(int));
    for (int i = 0; i < n; i++)
    {
        A[i] = i+1;
    }

    // int * B = (int*) realloc(A, (n/2)*sizeof(int)); // we also reduce the size of an array, length will be i<(n/2)
       int * B = (int*)realloc(A, 2*n*sizeof(int)); // we also extend the size of an array, length will be i<2*n
    // int * B = (int *)realloc (NULL, 0);  // acts as a free
    // int * B = (int *) realloc (NULL, n*sizeof(int)); // acts as a malloc 
    for (int i = 0; i < n; i++)
    {
        printf("%d ", B[i]);
    }
}