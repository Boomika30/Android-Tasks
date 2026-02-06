#include <stdio.h>
 // Arrays as function argument
int sumOfElements(int A[], int size){
    int i, sum = 0;
    for ( i = 0; i < size; i++)
    {
        sum = sum + A[i];
    }
    return sum;
}

void main(){
    int A[] = {1, 2, 3, 4, 5};
    printf("%d\n", sizeof(A)); // 20 = 5*4 (5 elements size)
    printf("%d\n", sizeof(A[0])); // one element size 4
    printf("%d\n", A); // address of the array's first element
    printf("%d\n", *A); // value of the array's first element
    int size = sizeof(A)/sizeof(A[0]);
    int total = sumOfElements(A, size);
    printf("%d", total);
}