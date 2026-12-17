#include <stdio.h>
#include <stdlib.h>


// ============================================================
// NODE STRUCTURE
// ============================================================

struct Node {
    int data;
    struct Node *next;
};


// ============================================================
// CREATE A NEW NODE
// ============================================================

struct Node* createNode(int data) {

    struct Node *newNode;

    newNode = (struct Node*)malloc(sizeof(struct Node));

    if (newNode == NULL) {
        printf("Memory allocation failed!\n");
        return NULL;
    }

    newNode->data = data;
    newNode->next = NULL;

    return newNode;
}


// ============================================================
// DISPLAY / TRAVERSE THE LIST
// ============================================================

void printList(struct Node *head) {

    struct Node *temp = head;

    while (temp != NULL) {

        printf("%d -> ", temp->data);

        temp = temp->next;
    }

    printf("NULL\n");
}


// ============================================================
// COUNT NUMBER OF NODES
// ============================================================

int countNodes(struct Node *head) {

    int count = 0;

    struct Node *temp = head;

    while (temp != NULL) {

        count++;

        temp = temp->next;
    }

    return count;
}


// ============================================================
// SEARCH FOR A VALUE
// Returns position if found
// Returns -1 if not found
// ============================================================

int search(struct Node *head, int key) {

    struct Node *temp = head;

    int position = 0;

    while (temp != NULL) {

        if (temp->data == key) {
            return position;
        }

        temp = temp->next;

        position++;
    }

    return -1;
}


// ============================================================
// INSERT AT FRONT
// ============================================================

void insertFront(struct Node **head, int data) {

    struct Node *newNode = createNode(data);

    newNode->next = *head;

    *head = newNode;
}


// ============================================================
// INSERT AT REAR
// ============================================================

void insertRear(struct Node **head, int data) {

    struct Node *newNode = createNode(data);

    // If list is empty
    if (*head == NULL) {

        *head = newNode;

        return;
    }

    struct Node *temp = *head;

    // Reach last node
    while (temp->next != NULL) {

        temp = temp->next;
    }

    // Connect last node to new node
    temp->next = newNode;
}


// ============================================================
// INSERT AT A GIVEN POSITION
// Position is 0-based
//
// Example:
// 10 -> 20 -> 30
//
// insertAt(&head, 1, 99)
//
// 10 -> 99 -> 20 -> 30
// ============================================================

void insertAt(struct Node **head, int position, int data) {

    // Invalid position
    if (position < 0) {

        printf("Invalid position!\n");

        return;
    }

    // Position 0 = insert at front
    if (position == 0) {

        insertFront(head, data);

        return;
    }

    struct Node *temp = *head;

    // Move to node BEFORE required position
    for (int i = 0; i < position - 1; i++) {

        if (temp == NULL) {
            printf("Position out of range!\n");
            return;
        }

        temp = temp->next;
    }

    // If position is beyond list
    if (temp == NULL) {

        printf("Position out of range!\n");

        return;
    }

    struct Node *newNode = createNode(data);

    // IMPORTANT: order matters
    newNode->next = temp->next;

    temp->next = newNode;
}


// ============================================================
// DELETE FIRST NODE
// ============================================================

void deleteFirst(struct Node **head) {

    // Empty list
    if (*head == NULL) {

        printf("List is empty!\n");

        return;
    }

    struct Node *temp = *head;

    *head = (*head)->next;

    free(temp);
}


// ============================================================
// DELETE LAST NODE
// ============================================================

void deleteLast(struct Node **head) {

    // Empty list
    if (*head == NULL) {
        printf("List is empty!\n");
        return;
    }

    // Only one node
    if ((*head)->next == NULL) {
        free(*head);
        *head = NULL;
        return;
    }

    struct Node *prev = *head;
    struct Node *curr = (*head)->next;
    // Reach last node
    while (curr->next != NULL) {
        prev = curr;
        curr = curr->next;
    }

    // Remove connection to last node
    prev->next = NULL;
    free(curr);
}


// ============================================================
// DELETE FIRST OCCURRENCE OF A VALUE
// ============================================================

void deleteValue(struct Node **head, int key) {

    struct Node *curr = *head;

    struct Node *prev = NULL;


    // Search for the value
    while (curr != NULL && curr->data != key) {

        prev = curr;

        curr = curr->next;
    }


    // Value not found
    if (curr == NULL) {

        printf("Value not found!\n");

        return;
    }


    // If value is in first node
    if (prev == NULL) {

        *head = curr->next;
    }

    // Otherwise skip current node
    else {

        prev->next = curr->next;
    }


    free(curr);
}


// ============================================================
// REVERSE LINKED LIST
// ============================================================

void reverse(struct Node **head) {

    struct Node *prev = NULL;

    struct Node *curr = *head;

    struct Node *next = NULL;


    while (curr != NULL) {

        // 1. Save next node
        next = curr->next;

        // 2. Reverse the link
        curr->next = prev;

        // 3. Move prev forward
        prev = curr;

        // 4. Move curr forward
        curr = next;
    }


    // New head is old last node
    *head = prev;
}


// ============================================================
// RECURSIVE PRINT
// ============================================================

void printRec(struct Node *head) {

    // Base case
    if (head == NULL) {

        return;
    }

    printf("%d -> ", head->data);

    printRec(head->next);
}


// ============================================================
// RECURSIVE COUNT
// ============================================================

int sizeRec(struct Node *head) {

    // Base case
    if (head == NULL) {

        return 0;
    }

    return 1 + sizeRec(head->next);
}


// ============================================================
// FIND MIDDLE NODE
// Slow-Fast Pointer Technique
//
// For even number of nodes,
// this returns the SECOND middle node.
// ============================================================

struct Node* findMiddle(struct Node *head) {

    struct Node *slow = head;

    struct Node *fast = head;


    while (fast != NULL && fast->next != NULL) {

        slow = slow->next;

        fast = fast->next->next;
    }


    return slow;
}


// ============================================================
// FIND NTH NODE FROM END
//
// Example:
//
// 10 -> 20 -> 30 -> 40 -> 50
//
// n = 2
//
// Answer = 40
// ============================================================

struct Node* nthFromEnd(struct Node *head, int n) {

    struct Node *fast = head;

    struct Node *slow = head;


    if (n <= 0) {

        return NULL;
    }


    // Move fast n positions ahead
    for (int i = 0; i < n; i++) {

        if (fast == NULL) {

            return NULL;
        }

        fast = fast->next;
    }


    // Move both until fast reaches NULL
    while (fast != NULL) {

        slow = slow->next;

        fast = fast->next;
    }


    return slow;
}


// ============================================================
// FREE ENTIRE LIST
// ============================================================

void freeList(struct Node **head) {

    struct Node *temp;

    while (*head != NULL) {

        temp = *head;

        *head = (*head)->next;

        free(temp);
    }
}


// ============================================================
// MAIN FUNCTION
// ============================================================

int main() {

    struct Node *head = NULL;

    int choice;
    int data;
    int position;
    int key;
    int n;

    do {

        printf("\n");
        printf("====================================\n");
        printf("       SINGLY LINKED LIST MENU\n");
        printf("====================================\n");

        printf("1.  Insert at Front\n");
        printf("2.  Insert at Rear\n");
        printf("3.  Insert at Position\n");
        printf("4.  Display List\n");
        printf("5.  Count Nodes\n");
        printf("6.  Search Element\n");
        printf("7.  Delete First\n");
        printf("8.  Delete Last\n");
        printf("9.  Delete by Value\n");
        printf("10. Reverse List\n");
        printf("11. Recursive Print\n");
        printf("12. Recursive Count\n");
        printf("13. Find Middle Coach\n");
        printf("14. Find Nth Node from End\n");
        printf("15. Exit\n");

        printf("====================================\n");

        printf("Enter your choice: ");
        scanf("%d", &choice);


        switch (choice) {


            // ----------------------------------------
            // INSERT FRONT
            // ----------------------------------------

            case 1:

                printf("Enter data: ");
                scanf("%d", &data);

                insertFront(&head, data);

                break;


            // ----------------------------------------
            // INSERT REAR
            // ----------------------------------------

            case 2:

                printf("Enter data: ");
                scanf("%d", &data);

                insertRear(&head, data);

                break;


            // ----------------------------------------
            // INSERT AT POSITION
            // ----------------------------------------

            case 3:

                printf("Enter position: ");
                scanf("%d", &position);

                printf("Enter data: ");
                scanf("%d", &data);

                insertAt(&head, position, data);

                break;


            // ----------------------------------------
            // DISPLAY
            // ----------------------------------------

            case 4:

                printf("Linked List:\n");

                printList(head);

                break;


            // ----------------------------------------
            // COUNT
            // ----------------------------------------

            case 5:

                printf("Number of nodes = %d\n",
                       countNodes(head));

                break;


            // ----------------------------------------
            // SEARCH
            // ----------------------------------------

            case 6:

                printf("Enter value to search: ");
                scanf("%d", &key);

                position = search(head, key);

                if (position == -1) {

                    printf("Element not found!\n");
                }

                else {

                    printf("Element found at position %d\n",
                           position);
                }

                break;


            // ----------------------------------------
            // DELETE FIRST
            // ----------------------------------------

            case 7:

                deleteFirst(&head);

                break;


            // ----------------------------------------
            // DELETE LAST
            // ----------------------------------------

            case 8:

                deleteLast(&head);

                break;


            // ----------------------------------------
            // DELETE BY VALUE
            // ----------------------------------------

            case 9:

                printf("Enter value to delete: ");
                scanf("%d", &key);

                deleteValue(&head, key);

                break;


            // ----------------------------------------
            // REVERSE
            // ----------------------------------------

            case 10:

                reverse(&head);

                printf("List reversed!\n");

                break;


            // ----------------------------------------
            // RECURSIVE PRINT
            // ----------------------------------------

            case 11:

                printRec(head);

                printf("NULL\n");

                break;


            // ----------------------------------------
            // RECURSIVE COUNT
            // ----------------------------------------

            case 12:

                printf("Number of nodes = %d\n",
                       sizeRec(head));

                break;


            // ----------------------------------------
            // MIDDLE COACH
            // ----------------------------------------

            case 13:

            {
                struct Node *middle = findMiddle(head);

                if (middle == NULL) {

                    printf("List is empty!\n");
                }

                else {

                    printf("Middle coach = %d\n",
                           middle->data);
                }

                break;
            }


            // ----------------------------------------
            // NTH NODE FROM END
            // ----------------------------------------

            case 14:

                printf("Enter n: ");
                scanf("%d", &n);

            {
                struct Node *result =
                    nthFromEnd(head, n);

                if (result == NULL) {

                    printf("Invalid n!\n");
                }

                else {

                    printf("%dth node from end = %d\n",
                           n,
                           result->data);
                }

                break;
            }


            // ----------------------------------------
            // EXIT
            // ----------------------------------------

            case 15:

                freeList(&head);

                printf("Program ended.\n");

                break;


            default:

                printf("Invalid choice!\n");
        }

    } while (choice != 15);


    return 0;
}