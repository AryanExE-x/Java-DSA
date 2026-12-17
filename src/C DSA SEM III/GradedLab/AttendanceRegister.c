#include <stdio.h>
#include <stdlib.h>

struct Node {
    int rollNo;
    int present;
    struct Node *next;
};

int main() {
    struct Node *head = NULL, *temp, *newNode;
    int n, i;

    printf("Enter number of students: ");
    scanf("%d", &n);

    for (i = 0; i < n; i++) {
        newNode = (struct Node*)malloc(sizeof(struct Node));

        printf("Enter roll number: ");
        scanf("%d", &newNode->rollNo);

        printf("Present? (1 = Yes, 0 = No): ");
        scanf("%d", &newNode->present);

        newNode->next = NULL;

        if (head == NULL) {
            head = newNode;
        } else {
            temp = head;

            while (temp->next != NULL) {
                temp = temp->next;
            }

            temp->next = newNode;
        }
    }

    // Display attendance
    temp = head;

    printf("\nAttendance Register:\n");

    while (temp != NULL) {
        printf("Roll No: %d - %s\n",
               temp->rollNo,
               temp->present ? "Present" : "Absent");

        temp = temp->next;
    }

    return 0;
}