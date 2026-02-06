#include <stdio.h>
#include <string.h>

// struct is a user defined datatype which is used to group the items of different types into a single type. The items inside the struct is the members of that.
// union is same as struct but it takes only the last initialized value. 
struct Student{
    char name1 [50];
    char name2 [50];
    char college [50];
    int age ;
    float cgpa;
};

int main(){
    struct Student student1;
    student1.age = 22;
    student1.cgpa = 89.05;
    strcpy(student1.name1, "Boomika");
    strcpy(student1.name2, "Gajendiran");
    strcpy(student1.college, "SBCEC"); // union takes the last initialized value

    printf("My name is %s %s. I have studied in %s college. I am %d years old. I have %f cgpa.", student1.name1, student1.name2, student1.college, student1.age, student1.cgpa);
}