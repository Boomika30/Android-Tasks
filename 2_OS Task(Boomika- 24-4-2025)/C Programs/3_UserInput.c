#include <stdio.h>

// How to get the input from the user.
void main(){
    int age = 22;

    printf("Enter your age: ");
    scanf("%d", &age); // Getting the input from the user

    printf("Your age is %d.", age);
}