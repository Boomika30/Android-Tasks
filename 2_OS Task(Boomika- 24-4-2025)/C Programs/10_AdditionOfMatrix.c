#include <stdio.h>

void main(){
    int arr1[2][2], arr2[2][2], i, j;

    printf("Enter the elements of first array: \n");
    for ( i = 0; i < 2; i++)
    {
        for ( j = 0; j < 2; j++)
        {
            scanf("%d", &arr1[i][j]);
        }
    }
    
    printf("Enter the elements of second array: \n");
    for ( i = 0; i < 2; i++)
    {
        for (j = 0; j < 2; j++)
        {
            scanf("%d", &arr2[i][j]);
        }
    }

    printf("Addition of two matrix is \n");
    for (i = 0; i < 2; i++)
    {
        for ( j = 0; j < 2; j++)
        {
            printf("%d ", arr1[i][j] + arr2[i][j]);
        }

        printf("\n");
    }
}