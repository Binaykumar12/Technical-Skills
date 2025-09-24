//wap to print greatest common divisor of two numbers using while loop 

#include <stdio.h>

int gcd(int m, int n) {
    while (n != 0) {
        int rem = m % n;
        m = n;
        n = rem;
    }
    return m;
}

int main() {
    int m, n;
    printf("Enter two numbers: ");
    scanf("%d %d", &m, &n);

    int result = gcd(m, n);
    printf("GCD = %d\n", result);

    return 0;
}
