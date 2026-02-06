#include <stdio.h>


int factorial(int n){
    if (n <= 1)  // base case
    {
       return 1;
    }
    // recursive case
    return n * factorial(n-1); // recursion -> A method call by itself
}

void main(){
    int n;
    printf("Enter the factorial number: \n");
    scanf("%d", &n);
    int result = factorial(n);
    printf("The factorial of %d is %d", n, result);
}