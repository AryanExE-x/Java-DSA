
#include <stdio.h>
#include <stdlib.h>

//CIRCULAR LINKEDLIST

struct Node {
    int data;
    struct Node* next;
};

// Insert at front
void insertFront(struct Node** head, int data) {
    struct Node* newNode = malloc(sizeof(struct Node));

    if (newNode == NULL) return;

    newNode->data = data;

    if (*head == NULL) {
        newNode->next = newNode;
        *head = newNode;
        return;
    }

    struct Node* last = *head;

    while (last->next != *head) {
        last = last->next;
    }

    newNode->next = *head;
    last->next = newNode;
    *head = newNode;
}

// Insert after the first node containing key
int insertAfter(struct Node* head, int key, int data) {
    if (head == NULL) return 0;

    struct Node* temp = head;

    do {
        if (temp->data == key) {
            struct Node* newNode = malloc(sizeof(struct Node));

            if (newNode == NULL) return 0;

            newNode->data = data;
            newNode->next = temp->next;
            temp->next = newNode;

            return 1;
        }

        temp = temp->next;
    } while (temp != head);

    return 0;
}

// Delete first node
int deleteFirst(struct Node** head) {
    if (*head == NULL) return -1;

    struct Node* temp = *head;
    int value = temp->data;

    // Only one node
    if (temp->next == temp) {
        free(temp);
        *head = NULL;
        return value;
    }

    struct Node* last = *head;

    while (last->next != *head) {
        last = last->next;
    }

    *head = temp->next;
    last->next = *head;

    free(temp);
    return value;
}

// Delete last node
int deleteLast(struct Node** head) {
    if (*head == NULL) return -1;

    struct Node* temp = *head;

    // Only one node
    if (temp->next == temp) {
        int value = temp->data;
        free(temp);
        *head = NULL;
        return value;
    }

    struct Node* prev = NULL;

    while (temp->next != *head) {
        prev = temp;
        temp = temp->next;
    }

    int value = temp->data;

    prev->next = *head;
    free(temp);

    return value;
}

// Delete first node containing key
int deleteValue(struct Node** head, int key) {
    if (*head == NULL) return 0;

    struct Node* curr = *head;
    struct Node* prev = NULL;

    do {
        if (curr->data == key) {
            // Only one node
            if (curr->next == curr) {
                free(curr);
                *head = NULL;
                return 1;
            }

            // Deleting head
            if (curr == *head) {
                struct Node* last = *head;

                while (last->next != *head) {
                    last = last->next;
                }

                *head = curr->next;
                last->next = *head;
            } 
            else {
                prev->next = curr->next;
            }

            free(curr);
            return 1;
        }

        prev = curr;
        curr = curr->next;

    } while (curr != *head);

    return 0;
}

// Traversal
void printForward(struct Node* head) {
    if (head == NULL) {
        printf("List is empty\n");
        return;
    }

    struct Node* temp = head;

    do {
        printf("%d -> ", temp->data);
        temp = temp->next;
    } while (temp != head);

    printf("(back to head)\n");
}

// Main function for testing
int main() {
    struct Node* head = NULL;

    insertFront(&head, 20);
    insertFront(&head, 10);
    insertAfter(head, 10, 15);

    printForward(head);
    // 10 -> 15 -> 20 -> (back to head)

    deleteFirst(&head);
    printForward(head);
    // 15 -> 20 -> (back to head)

    deleteLast(&head);
    printForward(head);
    // 15 -> (back to head)

    deleteValue(&head, 15);
    printForward(head);
    // List is empty

    return 0;
}
