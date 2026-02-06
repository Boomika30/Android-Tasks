#include <stdio.h>

void main(){
    printf("Multidimensional Array\n");
    int a, b, c;
    printf("Enter the a value:\n");
    scanf("%d", &a);
    printf("Enter the b value:\n");
    scanf("%d", &b);
    printf("Enter the c value:\n");
    scanf("%d", &c);
    int arr[a][b][c], i, j, k;


    for ( i = 0; i < a; i++)
    {
        for ( j = 0; j < b; j++)
        {
            for ( k = 0; k < c; k++)
            {
                printf("Enter the element: \n");
                scanf("%d", &arr[i][j][k]);
            }
            
        }
        
    }

    printf("Three dimensional Array: \n");
    for ( i = 0; i < a; i++)
    {
        for ( j = 0; j < b; j++)
        {
            for ( k = 0; k < c; k++)
            {
                printf("%d ", arr[i][j][k]);
            }
            printf("\n");
        }
        printf("\n");
    }
    
}