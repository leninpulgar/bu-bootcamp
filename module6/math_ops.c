#include <stdio.h>

void print_math(int a, int b) {
    
    int sum = a + b;
    int product = a * b;

    printf("Sum: %d\n", sum);
    printf("Product: %d\n", product);

}

int main() {

    int number1;
    int number2;

    printf("Enter first number: ");
    scanf("%d", &number1);
    printf("Enter second number: ");
    scanf("%d", &number2);
    
    print_math(number1, number2);

    return 0;
}