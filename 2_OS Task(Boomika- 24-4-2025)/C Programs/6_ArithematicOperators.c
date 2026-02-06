#include <stdio.h>

void main(){
    int a = 10;
    int b = 5;
    int sum = a+b; // Addition

    printf("%d ", &b); // &b -> memory address of b variable
    // Increment operator
    a++; // 10 -> 11
    int sub = a-b; // Subtraction
    int mul = a*b; // Multiplication

    printf("%d ", &a); // &a -> memory address of a variable
    // Decrement Operator
    a--; // 11 -> 10
    int div = a/b; // Division
    int mod = a%b; // Modulus

    int c = 6;
    c++;

    printf("%d ", c);
    printf("%d ", sum);
    printf("%d ", sub);
    printf("%d ", mul);
    printf("%d ", div);
    printf("%d ", mod);
    printf("%d ", a++); // a value is printed as 10 then incremented by one. so now a = 11;
    printf("%d ", ++a); // a value is already 11 now preincremented by one. so now a = 12;
    printf("%d ", b--);
    printf("%d", --b);

}