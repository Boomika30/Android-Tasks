#include <stdio.h>
 // Pointers
void main(){
    int a = 5;
    int *p = &a;

    printf("%d\n", a); // 5
    printf("%d\n", *p); // 5
    printf("%d\n", p); // address of a
    printf("%d\n", *p+1); // 6
    printf("%d\n", p+1); // address of a
    *p = 10;
    printf("%d\n", a); // 10
    int **q = &p;
    printf("%d\n", *q); // address of a
    printf("%d\n", **q); // value of a 10
    int ***r = &q;
    printf("%d\n", **r); // address of a 
    printf("%d\n", ***r); // value of a 10
    **q = ***r + 5;
    printf("%d\n", **q); // value of a 15
    char *c;
    c = (char*)p; // Typecasting ( pointer to integer -> pointer to character)
    printf("%d\n", c); // address
    printf("%d\n", *c); // value
    printf("%d\n", c+1); // address - pointer arithmetic
    printf("%d\n", *c+1); // value 
    void *d;
    d = p; // no need to typecast for void 
    printf("%d\n", d);
    printf("%d\n", d+2); // possible, dereferencing is not possible *d or *d+1 for void
}