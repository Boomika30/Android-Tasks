#include <stdio.h>

// Getting the values for the matrix from the user and prints it. Transpose the matrix and printing it.
void main(){
    int arr[3][3],arr2[3][3], i, j;

    for ( i = 0; i < 3; i++)
    {
        for ( j = 0; j < 3; j++)
        {
            printf("Enter the element: ");
            scanf("%d", &arr[i][j]);
        }
    }

    printf("Original matrix \n");
    for ( i = 0; i < 3; i++)
    {
        for ( j = 0; j < 3; j++)
        {
            printf("%d ", arr[i][j]);
        }
        printf("\n");
    }

    // Transpose of matrix
    for ( i = 0; i < 3; i++)
    {
        for ( j = 0; j < 3; j++)
        {
            arr2[i][j] = arr[j][i];
        }
        
    }
    
    printf("Transpose of the matrix \n");
    for ( i = 0; i < 3; i++)
    {
        for ( j = 0; j < 3; j++)
        {
            printf("%d ", arr2[i][j]);
        }
        printf("\n");  
    }
}