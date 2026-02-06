#include <stdio.h>

// Conditional statements
void main(){
    int a ;
    int b ;
    printf("Enter number a: ");
    scanf("%d", &a);
    printf("Enter number b: ");
    scanf("%d", &b);
    if (a>b){
        printf("a is greater than b");
    }else if (a<b){
        printf("a is less than b");
    }else if (a==b)    {
        printf("a and b are equal");
    }else{
        printf("Error occurred....");
    }
}