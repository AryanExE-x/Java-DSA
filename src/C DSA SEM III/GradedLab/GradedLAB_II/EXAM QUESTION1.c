#include <stdio.h>
#include <stdlib.h>

struct Coach {
    int coachNo;
    struct Coach *next;
};

struct Train {
    struct Coach *head;
};

// Insert at front
void addFront(struct Train *t) {
    struct Coach *newCoach = (struct Coach*)malloc(sizeof(struct Coach));

    printf("Enter coach number: ");
    scanf("%d", &newCoach->coachNo);

    newCoach->next = t->head;
    t->head = newCoach;
}

// Insert at end
void addEnd(struct Train *t) {
    struct Coach *newCoach = (struct Coach*)malloc(sizeof(struct Coach));

    printf("Enter coach number: ");
    scanf("%d", &newCoach->coachNo);

    newCoach->next = NULL;

    if (t->head == NULL) {
        t->head = newCoach;
        return;
    }

    struct Coach *temp = t->head;

    while (temp->next != NULL) {
        temp = temp->next;
    }

    temp->next = newCoach;
}

// Insert at any position (1-based)
void addPosition(struct Train *t) {
    int pos, i;
    printf("Enter position: ");
    scanf("%d", &pos);

    if (pos < 1) {
        printf("Invalid position!\n");
        return;
    }

    if (pos == 1) {
        addFront(t);
        return;
    }

    struct Coach *temp = t->head;

    for (i = 1; i < pos - 1 && temp != NULL; i++) {
        temp = temp->next;
    }

    if (temp == NULL) {
        printf("Invalid position!\n");
        return;
    }

    struct Coach *newCoach = (struct Coach*)malloc(sizeof(struct Coach));

    printf("Enter coach number: ");
    scanf("%d", &newCoach->coachNo);

    newCoach->next = temp->next;
    temp->next = newCoach;
}

// Delete at front
void deleteFront(struct Train *t) {
    if (t->head == NULL) {
        printf("Train is empty!\n");
        return;
    }

    struct Coach *temp = t->head;
    t->head = t->head->next;
    free(temp);
}

// Delete at end
void deleteEnd(struct Train *t) {
    if (t->head == NULL) {
        printf("Train is empty!\n");
        return;
    }

    if (t->head->next == NULL) {
        free(t->head);
        t->head = NULL;
        return;
    }

    struct Coach *temp = t->head;

    while (temp->next->next != NULL) {
        temp = temp->next;
    }

    free(temp->next);
    temp->next = NULL;
}

// Delete at any position (1-based)
void deletePosition(struct Train *t) {
    int pos, i;
    printf("Enter position: ");
    scanf("%d", &pos);

    if (pos < 1 || t->head == NULL) {
        printf("Invalid position or empty train!\n");
        return;
    }

    if (pos == 1) {
        deleteFront(t);
        return;
    }

    struct Coach *temp = t->head;

    for (i = 1; i < pos - 1 && temp != NULL; i++) {
        temp = temp->next;
    }

    if (temp == NULL || temp->next == NULL) {
        printf("Invalid position!\n");
        return;
    }

    struct Coach *del = temp->next;
    temp->next = del->next;
    free(del);
}

// Display train
void display(struct Train *t) {
    struct Coach *temp = t->head;

    if (temp == NULL) {
        printf("Train is empty!\n");
        return;
    }

    printf("Train: ");

    while (temp != NULL) {
        printf("%d -> ", temp->coachNo);
        temp = temp->next;
    }

    printf("NULL\n");
}

int main() {
    struct Train t;
    t.head = NULL;

    int choice;

    do {
        printf("\n--- TRAIN LINKED LIST ---\n");
        printf("1. Add at front\n");
        printf("2. Add at end\n");
        printf("3. Add at position\n");
        printf("4. Delete at front\n");
        printf("5. Delete at end\n");
        printf("6. Delete at position\n");
        printf("7. Display\n");
        printf("8. Exit\n");

        printf("Enter choice: ");
        scanf("%d", &choice);

        switch (choice) {
            case 1:
                addFront(&t);
                break;

            case 2:
                addEnd(&t);
                break;

            case 3:
                addPosition(&t);
                break;

            case 4:
                deleteFront(&t);
                break;

            case 5:
                deleteEnd(&t);
                break;

            case 6:
                deletePosition(&t);
                break;

            case 7:
                display(&t);
                break;

            case 8:
                printf("Exiting...\n");
                break;

            default:
                printf("Invalid choice!\n");
        }

    } while (choice != 8);

    return 0;
}