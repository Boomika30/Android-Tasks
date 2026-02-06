#include <stdio.h>

// Fuction Pointers
int add(int a, int b){
    return a + b;
}

int sub(int a, int b){
    return a - b;
}

int main(){
    // function pointer variable
    int (*operation)(int , int);
    char c;
    int num1, num2, result;
    printf("Enter the operator\n");
    scanf("%c", &c);
    printf("Enter the value 1 : \n");
    scanf("%d", &num1);
    printf("Enter the value 2: \n");
    scanf("%d", &num2);

    if (c == '+')
    {
        operation = add;
    }
    else if (c == '-')
    {
        operation = sub;
    }
    else
    {
        printf("Invalid operation");
    }
    result = operation(num1, num2); // we can also give add(num1, num2);
    printf("Result is %d", result);
    return 0;
}