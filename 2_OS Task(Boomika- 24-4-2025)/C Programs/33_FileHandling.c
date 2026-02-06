#include <stdio.h>

// How to create and write a file
int main(){
    FILE *fp;
    fp = fopen("example.txt", "w");
    fprintf(fp, "%s", "Hello World!!");
    fclose(fp);
    return 0;
}

// How to read a file
int main(){
    FILE *fp;
    char c[100];
    fp = fopen("example.txt", "r");
    printf("%s", fgets(c, 50, fp));
    fclose(fp);
    return 0;
}