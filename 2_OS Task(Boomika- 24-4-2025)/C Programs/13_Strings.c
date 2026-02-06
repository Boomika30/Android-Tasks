#include <stdio.h>
#include <string.h>

void main(){
    int n, i;
    char string[10];
    char string2[10];
    //printf("Enter n : ");   Here the user mentioned the length of the string
    //scanf("%d", &n);

    printf("Enter the string: ");
    scanf("%s", &string); 

    printf("Enter the string: ");
    scanf("%s", &string2);

    //strcat(string, string2); // concatenation
    //n = strlen(string); // compiler find the length of the string
    printf("String is %s\n", string); // no need to mention the n value
    printf("String compare is %d\n", strcmp(string, string2)); // if the string is same it returns 0 or else returns negative values
    printf("String reverse %s", strrev(string));

    // Another way of print the string. For this method only we can mention the n value
    /*for (i = 0; i < n; i++)
    {
        printf("%c", string[i]);
    }*/
}