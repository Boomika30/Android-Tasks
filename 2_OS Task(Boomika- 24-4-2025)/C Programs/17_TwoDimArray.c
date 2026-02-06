#include <stdio.h>

// Two dimensional array
void main(){
    int arr[3][3], i, j; // i -> row , j -> column

    for ( i = 0; i < 3; i++) 
    {
        for ( j = 0; j < 3; j++) 
        {
            printf("Enter the element: ");
            scanf("%d", &arr[i][j]); 
        } 
    }

    for ( i = 0; i < 3; i++)
    {
        for ( j = 0; j < 3; j++)
        {
            printf("%d ", arr[i][j]); // possibilities (0,0), (0,1), (0,2),  (1,0), (1,1), (1,2),  (2,0), (2,1), (2,2) 
        }
        printf("\n");   
    }  
}