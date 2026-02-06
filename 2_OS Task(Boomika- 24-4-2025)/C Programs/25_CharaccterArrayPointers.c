#include <stdio.h>

// C[i] -> Pointer as array
void print(char* C){
    int i;
    while (C[i] != '\0') // -> in the place of *C we also use the C[i] and *(C+i)
    {
        printf("%c", C[i]);
        i++; // if we use the C[i] we have to increment the i++. if we use *C we can put C++.
    }
}

void main(){
    char C[20] = "World";
    print(C);
}

// *C -> Pointer notation
// *(C+i) -> Pointer arithmetic
// C[i] -> Array notation
// This is the different use ways for arrays using pointers.
