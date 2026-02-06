#include <stdio.h>
// Swapping two values
void swap(int *x, int *y){
    int temp = *x;
    *x = *y;
    *y = temp;
}

void main(){
    int a = 10;
    int b = 20;
    printf("Before swapping\n");
    printf("%d %d\n", a, b);

    swap(&a, &b);
    printf("After swapping\n");
    printf("%d %d", a, b);
}