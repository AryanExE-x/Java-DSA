#include <stdio.h>
#include <stdlib.h>

struct Node {
    int data;
    struct Node* next;
};

// Create a new node
struct Node* createNode(int data) {
    struct Node* newNode = (struct Node*)malloc(sizeof(struct Node));

    newNode->data = data;
    newNode->next = NULL;

    return newNode;
}

// Insert at end
void insertAtEnd(struct Node** head, int data) {

    struct Node* newNode = createNode(data);

    // If list is empty
    if (*head == NULL) {
        *head = newNode;
        return;
    }

    struct Node* temp = *head;

    while (temp->next != NULL) {
        temp = temp->next;
    }

    temp->next = newNode;
}

// Reverse a linked list
struct Node* reverse(struct Node* head) {

    struct Node* prev = NULL;
    struct Node* curr = head;
    struct Node* next = NULL;

    while (curr != NULL) {

        next = curr->next;
        curr->next = prev;
        prev = curr;
        curr = next;
    }

    return prev;
}

// Check palindrome
int isPalindrome(struct Node* head) {

    if (head == NULL || head->next == NULL)
        return 1;

    // Find middle
    struct Node* slow = head;
    struct Node* fast = head;

    while (fast->next!=NULL && fast->next->next!=NULL) {
        slow = slow->next;
        fast = fast->next->next;
    }

    // Reverse second half
    struct Node* secondHalf = reverse(slow->next);

    // Compare both halves
    struct Node* firstHalf = head;
    struct Node* temp = secondHalf;

    while (temp != NULL) {

        if (firstHalf->data != temp->data)
            return 0;

        firstHalf = firstHalf->next;
        temp = temp->next;
    }

    return 1;
}

int main() {

    struct Node* head = NULL;

    insertAtEnd(&head, 1);
    insertAtEnd(&head, 2);
    insertAtEnd(&head, 3);
    insertAtEnd(&head, 3);
    insertAtEnd(&head, 2);
    insertAtEnd(&head, 1);

    if (isPalindrome(head))
        printf("Palindrome\n");
    else
        printf("Not a Palindrome\n");

    return 0;
}