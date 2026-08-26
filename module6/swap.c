#include <stdio.h>

void swap(int *a, int *b) {
    int temp = *a;
    *a = *b;
    *b = temp;
}

/* No pointers, Takes values, So output will be unchanged cause it's working with copies */
void broken_swap(int a, int b) {
    int temp = a;
    a = b;
    b = temp;
}

void swap_doubles(double *a, double *b){
    double temp = *a;
    *a = *b;
    *b = temp;
}

int main() {

    int x = 10;
    int y = 20;

    double a = 2.50;
    double b = 3.50;

    printf("Before: x = %d, y = %d\n", x, y);

    broken_swap(x, y);
    printf("Broken swap: x = %d, y = %d\n", x, y);

    swap(&x, &y);
    printf("After: x = %d, y = %d\n", x, y);

    printf("Before double: a = %.2f, b = %.2f\n", a, b);
    swap_doubles(&a, &b);
    printf("After double: a = %.2f, b = %.2f\n", a, b);

    return 0;
}