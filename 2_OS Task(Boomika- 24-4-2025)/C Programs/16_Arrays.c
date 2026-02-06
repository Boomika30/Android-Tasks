#include <stdio.h> //Standard input output Header file

// Getting the list of student's height using integer array.
void main(){
    int height[20], i;
    printf("Enter the heights of the students:\n");

    for (i = 0; i < 5; i++)
    {
        scanf("%d", &height[i]);
    }

    printf("Heights of the Students is ");
    for (i = 0; i < 20; i++)
    {
        printf("\n%d", height[i]);
    }
}