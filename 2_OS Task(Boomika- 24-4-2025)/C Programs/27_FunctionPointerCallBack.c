#include <stdio.h>

// function pointer call backs
void A(){
    printf("Hello!!");
}

void B(void (*ptr)()){
    ptr();
}

int main(){
    B(A);
    A(B);
    A();
}


