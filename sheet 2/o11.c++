#include<iostream>
using namespace std;

struct Student{
    char name[50];
    int age;
    float marks;

};

int main(){
    struct Student s[5];
    int i;
    for(i=0; i<5;i++){
        printf("Enter name ,age and marks of student %d ",i+1);
        scanf ("%s %d %f",&s[i].name,&s[i].age,&s[i].marks);

    }
    printf("\nStudent Information :\n");
    for(i=0;i<5;i++){
        printf("Name: %s, Age =%d ,Marks = %.2f\n",s[i].name,s[i].age,s[i].marks);
    }
    return 0;
}