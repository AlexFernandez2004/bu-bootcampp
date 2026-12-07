#include <stdio.h>

/* Swaps two integers using pointers.
 * The function receives the ADDRESSES of the caller's variables,
 * so writing through *a and *b changes the originals in main. */
void swap(int *a, int *b)
{
    int temp = *a;
    *a = *b;
    *b = temp;
}

/* Deliberately broken swap: takes the values, not pointers.
 * This does NOT work because C passes arguments by value: the function
 * receives copies of x and y, not their addresses. It swaps its own local
 * copies, which are discarded when the function returns, so the caller's
 * variables are left unchanged. */
void broken_swap(int a, int b)
{
    int temp = a;
    a = b;
    b = temp;
}

int main(void)
{
    int x = 10;
    int y = 20;

    printf("=== swap (with pointers) ===\n");
    printf("Before swap: x = %d, y = %d\n", x, y);
    swap(&x, &y);
    printf("After swap:  x = %d, y = %d\n", x, y);

    int p = 10;
    int q = 20;

    printf("\n=== broken_swap (no pointers) ===\n");
    printf("Before broken_swap: p = %d, q = %d\n", p, q);
    broken_swap(p, q);
    printf("After broken_swap:  p = %d, q = %d  (unchanged: the function only got copies)\n", p, q);

    return 0;
}
