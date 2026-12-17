#include <stdio.h>
#include <stdlib.h>

struct Node {
    int coach;
    struct Node *next;
};

int main() {
    struct Node *head = NULL;
    struct Node *temp;
    struct Node *newNode;
    int n, i;

    printf("Enter number of coaches: ");
    scanf("%d", &n);

    // Create the train
    for (i = 1; i <= n; i++) {
        newNode = (struct Node *)malloc(sizeof(struct Node));

        newNode->coach = i;
        newNode->next = NULL;

        if (head == NULL) {
            head = newNode;
        }
        else {
            temp = head;

            while (temp->next != NULL) {
                temp = temp->next;
            }

            temp->next = newNode;
        }
    }

    // Find middle coach
    struct Node *slow = head;
    struct Node *fast = head;

    while (fast != NULL && fast->next != NULL) {
        slow = slow->next;
        fast = fast->next->next;
    }

    printf("Middle coach = %d\n", slow->coach);

    return 0;
}