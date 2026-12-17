
/* EDITABLE REGION */

#include <stdio.h>
#include <stdlib.h>
struct StackNode {
    int data;
    struct StackNode *next;
};

// 1. Check whether stack is empty
int isStackEmpty(struct StackNode* top) {
    return top == NULL;
}

// 2. Push a character onto the stack
void push(struct StackNode** top, char c) {
    struct StackNode* newNode = malloc(sizeof(struct StackNode));

    if (newNode == NULL) {
        return;
    }

    newNode->data = c;
    newNode->next = *top;
    *top = newNode;
}

// 3. Pop a character from the stack
int pop(struct StackNode** top) {
    if (*top == NULL) {
        return -1;
    }

    struct StackNode* temp = *top;
    int value = temp->data;

    *top = temp->next;
    free(temp);

    return value;
}

// 4. Check whether circular queue is empty
int isQueueEmpty(struct CQueue* q) {
    return q->front == -1 && q->rear == -1;
}

// 5. Enqueue a character into the circular queue
int enqueue(struct CQueue* q, char c) {
    // Queue full
    if ((q->rear + 1) % 7 == q->front) {
        return 0;
    }

    // First element
    if (isQueueEmpty(q)) {
        q->front = 0;
        q->rear = 0;
    } 
    else {
        q->rear = (q->rear + 1) % 7;
    }

    q->arr[q->rear] = c;

    return 1;
}

// 6. Dequeue a character from the circular queue
int dequeue(struct CQueue* q) {
    if (isQueueEmpty(q)) {
        return -1;
    }

    int value = q->arr[q->front];

    // Last element removed
    if (q->front == q->rear) {
        q->front = -1;
        q->rear = -1;
    } 
    else {
        q->front = (q->front + 1) % 7;
    }

    return value;
}

// 7. Check whether a word is a palindrome
int isPalindrome(const char* word,
                 struct StackNode** top,
                 struct CQueue* q,
                 char reversed[]) {

    int i = 0;

    // Push and enqueue each character
    while (word[i] != '\0') {
        push(top, word[i]);

        if (!enqueue(q, word[i])) {
            // Restore empty structures if enqueue fails
            while (!isStackEmpty(*top)) {
                pop(top);
            }

            while (!isQueueEmpty(q)) {
                dequeue(q);
            }

            reversed[0] = '\0';
            return 0;
        }

        i++;
    }

    // Pop stack to get reversed word
    for (int j = 0; j < i; j++) {
        reversed[j] = (char)pop(top);
    }

    reversed[i] = '\0';

    // Compare original order from queue with reversed word
    int palindrome = 1;

    for (int j = 0; j < i; j++) {
        int c = dequeue(q);

        if (c != (unsigned char)reversed[j]) {
            palindrome = 0;
        }
    }

    return palindrome;
}

/* END EDITABLE REGION */
