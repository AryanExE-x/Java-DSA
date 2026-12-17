
#include <stdio.h>

#define MAX 100

struct Node {
    int data;
    int prev;
    int next;
};

struct Node list[MAX];

int head = -1;
int tail = -1;
int freeIndex = 0;

// Allocate a new node
int createNode(int data) {
    if (freeIndex >= MAX) {
        printf("List is full!\n");
        return -1;
    }

    int index = freeIndex++;

    list[index].data = data;
    list[index].prev = -1;
    list[index].next = -1;

    return index;
}

// Insert at front
void insertFront(int data) {
    int newNode = createNode(data);

    if (newNode == -1) return;

    if (head == -1) {
        head = tail = newNode;
    } else {
        list[newNode].next = head;
        list[head].prev = newNode;
        head = newNode;
    }
}

// Insert at rear
void insertRear(int data) {
    int newNode = createNode(data);

    if (newNode == -1) return;

    if (head == -1) {
        head = tail = newNode;
    } else {
        list[tail].next = newNode;
        list[newNode].prev = tail;
        tail = newNode;
    }
}

// Insert after a 1-based position
void insertAfterPosition(int pos, int data) {
    if (pos < 1 || head == -1) {
        printf("Invalid position!\n");
        return;
    }

    int temp = head;

    for (int i = 1; i < pos && temp != -1; i++) {
        temp = list[temp].next;
    }

    if (temp == -1) {
        printf("Invalid position!\n");
        return;
    }

    if (temp == tail) {
        insertRear(data);
        return;
    }

    int newNode = createNode(data);

    if (newNode == -1) return;

    int nextNode = list[temp].next;

    list[newNode].prev = temp;
    list[newNode].next = nextNode;

    list[nextNode].prev = newNode;
    list[temp].next = newNode;
}

// Delete first node
void deleteFirst() {
    if (head == -1) {
        printf("List is empty!\n");
        return;
    }

    int temp = head;

    if (head == tail) {
        head = tail = -1;
    } else {
        head = list[head].next;
        list[head].prev = -1;
    }

    printf("Deleted: %d\n", list[temp].data);
}

// Delete last node
void deleteLast() {
    if (tail == -1) {
        printf("List is empty!\n");
        return;
    }

    int temp = tail;

    if (head == tail) {
        head = tail = -1;
    } else {
        tail = list[tail].prev;
        list[tail].next = -1;
    }

    printf("Deleted: %d\n", list[temp].data);
}

// Delete first node containing a value
void deleteValue(int value) {
    int temp = head;

    while (temp != -1 && list[temp].data != value) {
        temp = list[temp].next;
    }

    if (temp == -1) {
        printf("Value not found!\n");
        return;
    }

    if (temp == head) {
        deleteFirst();
        return;
    }

    if (temp == tail) {
        deleteLast();
        return;
    }

    int p = list[temp].prev;
    int n = list[temp].next;

    list[p].next = n;
    list[n].prev = p;

    printf("Deleted: %d\n", list[temp].data);
}

// Traverse forward
void displayForward() {
    int temp = head;

    printf("Forward: ");

    while (temp != -1) {
        printf("%d ", list[temp].data);
        temp = list[temp].next;
    }

    printf("\n");
}

// Traverse backward
void displayBackward() {
    int temp = tail;

    printf("Backward: ");

    while (temp != -1) {
        printf("%d ", list[temp].data);
        temp = list[temp].prev;
    }

    printf("\n");
}

// Main function
int main() {
    int choice, data, pos;

    while (1) {
        printf("\n--- Doubly Linked List (Array) ---\n");
        printf("1. Insert at front\n");
        printf("2. Insert at rear\n");
        printf("3. Insert after position\n");
        printf("4. Delete first\n");
        printf("5. Delete last\n");
        printf("6. Delete a value\n");
        printf("7. Display forward\n");
        printf("8. Display backward\n");
        printf("9. Exit\n");

        printf("Enter choice: ");
        scanf("%d", &choice);

        switch (choice) {
            case 1:
                printf("Enter data: ");
                scanf("%d", &data);
                insertFront(data);
                break;

            case 2:
                printf("Enter data: ");
                scanf("%d", &data);
                insertRear(data);
                break;

            case 3:
                printf("Enter position: ");
                scanf("%d", &pos);
                printf("Enter data: ");
                scanf("%d", &data);
                insertAfterPosition(pos, data);
                break;

            case 4:
                deleteFirst();
                break;

            case 5:
                deleteLast();
                break;

            case 6:
                printf("Enter value to delete: ");
                scanf("%d", &data);
                deleteValue(data);
                break;

            case 7:
                displayForward();
                break;

            case 8:
                displayBackward();
                break;

            case 9:
                return 0;

            default:
                printf("Invalid choice!\n");
        }
    }
}
