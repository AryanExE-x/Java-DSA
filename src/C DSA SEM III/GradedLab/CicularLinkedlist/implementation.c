
#include <stdio.h>
#include <stdlib.h>

struct Node {
    int data;
    struct Node *next;
};

// Pointer to the last node
struct Node *last = NULL;

// 1. Create a circular linked list
void create(int n) {
    int value;

    for (int i = 0; i < n; i++) {
        printf("Enter data: ");
        scanf("%d", &value);

        struct Node *newNode =
            (struct Node *)malloc(sizeof(struct Node));

        if (newNode == NULL) {
            printf("Memory allocation failed!\n");
            return;
        }

        newNode->data = value;

        if (last == NULL) {
            newNode->next = newNode;
            last = newNode;
        } else {
            newNode->next = last->next;
            last->next = newNode;
            last = newNode;
        }
    }
}

// 2. Insert at head
void insertHead(int value) {
    struct Node *newNode =
        (struct Node *)malloc(sizeof(struct Node));

    if (newNode == NULL) {
        printf("Memory allocation failed!\n");
        return;
    }

    newNode->data = value;

    if (last == NULL) {
        newNode->next = newNode;
        last = newNode;
    } else {
        newNode->next = last->next;
        last->next = newNode;
    }

    printf("Node inserted at head.\n");
}

// 3. Insert at rear
void insertRear(int value) {
    struct Node *newNode =
        (struct Node *)malloc(sizeof(struct Node));

    if (newNode == NULL) {
        printf("Memory allocation failed!\n");
        return;
    }

    newNode->data = value;

    if (last == NULL) {
        newNode->next = newNode;
        last = newNode;
    } else {
        newNode->next = last->next;
        last->next = newNode;
        last = newNode;
    }

    printf("Node inserted at rear.\n");
}

// 4. Traversal
void traversal() {
    if (last == NULL) {
        printf("List is empty.\n");
        return;
    }

    struct Node *temp = last->next;  // Head

    printf("Circular Linked List: ");

    do {
        printf("%d -> ", temp->data);
        temp = temp->next;
    } while (temp != last->next);

    printf("(back to head)\n");
}

// 5. Delete at head
void deleteHead() {
    if (last == NULL) {
        printf("List is empty. Nothing to delete.\n");
        return;
    }

    struct Node *head = last->next;

    // Only one node
    if (head == last) {
        free(head);
        last = NULL;
    } else {
        last->next = head->next;
        free(head);
    }

    printf("Head node deleted.\n");
}

// 6. Delete at rear
void deleteRear() {
    if (last == NULL) {
        printf("List is empty. Nothing to delete.\n");
        return;
    }

    struct Node *temp = last;

    // Only one node
    if (last->next == last) {
        free(last);
        last = NULL;
    } else {
        // Find the node before last
        temp = last->next;

        while (temp->next != last) {
            temp = temp->next;
        }

        temp->next = last->next;
        free(last);
        last = temp;
    }

    printf("Rear node deleted.\n");
}

// Main function
int main() {
    int choice, n, value;

    while (1) {
        printf("\n\n--- Circular Linked List Menu ---\n");
        printf("1. Create\n");
        printf("2. Insert at head\n");
        printf("3. Insert at rear\n");
        printf("4. Traversal\n");
        printf("5. Delete at head\n");
        printf("6. Delete at rear\n");
        printf("7. Exit\n");

        printf("Enter your choice: ");
        scanf("%d", &choice);

        switch (choice) {
            case 1:
                printf("Enter number of nodes: ");
                scanf("%d", &n);

                if (n < 0) {
                    printf("Number of nodes cannot be negative.\n");
                } else {
                    create(n);
                }
                break;

            case 2:
                printf("Enter value: ");
                scanf("%d", &value);
                insertHead(value);
                break;

            case 3:
                printf("Enter value: ");
                scanf("%d", &value);
                insertRear(value);
                break;

            case 4:
                traversal();
                break;

            case 5:
                deleteHead();
                break;

            case 6:
                deleteRear();
                break;

            case 7:
                // Free remaining nodes
                while (last != NULL) {
                    deleteHead();
                }
                printf("Program terminated.\n");
                return 0;

            default:
                printf("Invalid choice. Try again.\n");
        }
    }

    return 0;
}
