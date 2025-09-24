//wap to swap two numbers using pointers and a function (call by reference)

#include<stdio.h>

void swap(int *n1, int *n2) {
    int temp = *n1;
    *n1 = *n2;
    *n2 = temp;

    printf("\nInside swap function: n1 = %d, n2 = %d", *n1, *n2);
}

int main() {
    int n = 10, m = 20;

    printf("Before swapping: n = %d, m = %d", n, m);

    swap(&n, &m); // pass addresses (call by reference)

    printf("\nAfter swapping in main: n = %d, m = %d\n", n, m);

    return 0;
}
