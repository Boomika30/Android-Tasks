#include <stdio.h>

// Arrays as function argument
void doubleTheValuesOfArray(int *A, int size){
    int i;
    for ( i = 0; i < size; i++)
    {
        A[i] = 2*A[i];
    }
}

void main(){
    int i;
    int A[] = {1, 2, 3, 4, 5};
    int size = sizeof(A)/sizeof(A[0]);
    doubleTheValuesOfArray(A, size);
    for ( i = 0; i < size; i++)
    {
        printf("%d ", A[i]);
    }
}