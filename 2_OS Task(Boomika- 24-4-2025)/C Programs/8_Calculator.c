#include <stdio.h>

void main(){
    int num1;
    int num2;
    char operation;
    printf("******** Welcome to a Simple Calculator Application ********\n");
    printf("Enter the first number: ");
    scanf("%d", &num1);
    printf("Enter the second number: ");
    scanf("%d", &num2);
    printf("Enter what operation you want to perform: ");
    scanf("\n%c", &operation);
    
    switch (operation)
    {
    case '+':
        printf("Addition of these two numbers is %d", num1+num2);
        break;
    
    case '-':
        printf("Addition of these two numbers is %d", num1-num2);
        break;

    case '*':
        printf("Addition of these two numbers is %d", num1*num2);
        break;

    case '/':
        printf("Addition of these two numbers is %d", num1/num2);
        break;

    case '%':
        printf("Addition of these two numbers is %d", num1%num2);
        break;

    default:
        printf("Incorrect Operation");
        break;
    }
}